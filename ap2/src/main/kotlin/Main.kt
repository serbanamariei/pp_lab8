import java.io.File

class Memento(private var state: String)
{
    fun getState(): String
    {
        return state
    }
}

class Caretaker
{
    private var savedStates=mutableListOf<Memento>()
    fun addMemento(memento: Memento)
    {
        savedStates.add(memento)
    }
    fun getSavedStates(): List<Memento>
    {
        return savedStates
    }
}

interface Observer
{
    fun update()
}

abstract class Observable {
    private var observers = mutableListOf<Observer>()
    fun add(o: Observer) {
        observers.add(o)
    }

    fun remove(o: Observer) {
        observers.remove(o)
    }

    fun notifyObservers()
    {
        observers.forEach { it.update() }
    }
}

class Originator: Observable()
{
    private var message: String = ""
    fun saveToMemento(): Memento
    {
        return Memento(message)
    }
    fun restoreFromMemento(memento: Memento)
    {
        message=memento.getState()
    }
    fun setMessage(message: String)
    {
        this.message=message
        notifyObservers()
    }
    fun getMessage(): String
    {
        return message
    }
}

class SmallWordConsumer(private val originator: Originator, private val caretaker: Caretaker): Observer
{
    private var cuvinte=0
    override fun update()
    {
        if(originator.getMessage().length<=7)
        {
            cuvinte++;
        }
        if(cuvinte>0 && cuvinte%10==0)
        {
            if(caretaker.getSavedStates().isNotEmpty())
            {
                originator.restoreFromMemento(caretaker.getSavedStates()[caretaker.getSavedStates().size%10])
                println("!!! restaurare stare ${originator.getMessage()}")
            }
        }
    }
}

class LargeWordConsumer(private val originator: Originator, private val caretaker: Caretaker): Observer
{
    private var cuvinte=0
    override fun update()
    {
        if(originator.getMessage().length>7)
        {
            cuvinte++
        }
        if(cuvinte>0 && cuvinte%7==0)
        {
            if(caretaker.getSavedStates().isNotEmpty())
            {
                originator.restoreFromMemento(caretaker.getSavedStates()[caretaker.getSavedStates().size%7])
                println("!!! restaurare stare ${originator.getMessage()}")
            }
        }
    }
}

fun main()
{
    var originator=Originator()
    var caretaker=Caretaker()

    originator.add(SmallWordConsumer(originator,caretaker))
    originator.add(LargeWordConsumer(originator,caretaker))

    var text= File("src/fisier.txt").readText()

    var words=text.split(' ')
    for (word in words)
    {
        originator.setMessage("$word")
        caretaker.addMemento(originator.saveToMemento())
    }

    println("ultimul cuvant procesat: ${originator.getMessage()}")

    println("istoric salvari:")
    caretaker.getSavedStates().forEachIndexed { index, memento ->
        println("salvare $index: ${memento.getState()}")
    }
}
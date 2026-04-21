interface logica
{
    fun calculeaza(inputs: List<Boolean>): Boolean
}

class fsm(): logica
{
    override fun calculeaza(inputs: List<Boolean>): Boolean
    {
        var state: Boolean=true
        for(input in inputs)
        {
            state=state && input
            if(!state)
                break
        }
        return state
    }
}

abstract class AND(
    protected val metodaCalcul: logica
)
{
    protected var inputs=mutableListOf<Boolean>()

    fun addInput(input: Boolean)
    {
        inputs.add(input)
    }

    abstract fun getRezultat(): Boolean
}

class ANDconcret(metodaCalcul: logica): AND(metodaCalcul)
{
    override fun getRezultat(): Boolean
    {
        return metodaCalcul.calculeaza(inputs)
    }
}

class BuilderAND(private val metodaCalcul: logica)
{
    private var nrInputs=2
    private var inputs=mutableListOf<Boolean>()

    fun setNrInputs(nrInputs: Int): BuilderAND
    {
        this.nrInputs=nrInputs
        return this
    }

    fun addInput(input: Boolean): BuilderAND
    {
        inputs.add(input)
        return this
    }

    fun build(): ANDconcret
    {
        if(inputs.size!=nrInputs)
            throw Exception("nr intrari incorect, trebuie sa fie ${nrInputs} intrari\n")

        val poarta=ANDconcret(metodaCalcul)
        inputs.forEach{poarta.addInput(it)}
        return poarta
    }
}

fun main()
{
    val poarta2=BuilderAND(fsm())
        .setNrInputs(2)
        .addInput(true)
        .addInput(false)
        .build()
    val poarta3=BuilderAND(fsm())
        .setNrInputs(3)
        .addInput(true)
        .addInput(false)
        .addInput(true)
        .build()
    val poarta4=BuilderAND(fsm())
        .setNrInputs(4)
        .addInput(true)
        .addInput(true)
        .addInput(true)
        .addInput(true)
        .build()
    val poarta8=BuilderAND(fsm())
        .setNrInputs(8)
        .addInput(true)
        .addInput(false)
        .addInput(true)
        .addInput(true)
        .addInput(true)
        .addInput(true)
        .addInput(false)
        .addInput(true)
        .build()

    println("Rezultat poarta 2 intrari = "+poarta2.getRezultat())
    println("Rezultat poarta 3 intrari = "+poarta3.getRezultat())
    println("Rezultat poarta 4 intrari = "+poarta4.getRezultat())
    println("Rezultat poarta 8 intrari = "+poarta8.getRezultat())
}
interface Handler
{
    fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
}

class CEOHandler(var next1: Handler?=null, var next2: Handler?=null):Handler
{
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
    {
        val parti=messageToBeProcessed.split(':',limit=2)
        if(forwardDirection=="Right")
        {
            if(parti[0]=="1")
            {
                println("Sunt CEO si prelucrez mesajul: ${parti[1]}")
                next2?.handleRequest("Up",messageToBeProcessed)
            }
            else
            {
                println("Transmit mesajul spre subaltern")
                next1?.handleRequest("Right",messageToBeProcessed)
            }
        }
        else if(forwardDirection=="Down")
        {
            println("Transmit mesajul ${parti[1]} spre lantul 2")
            next2?.handleRequest("Down",messageToBeProcessed)
        }
        else if(forwardDirection=="Up")
        {
            println("Am primit mesajul ${parti[1]}")
            next1?.handleRequest("Up",messageToBeProcessed)
        }
    }
}

class ExecutiveHandler(var next1: Handler?=null, var next2: Handler?=null):Handler
{
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
    {
        val parti=messageToBeProcessed.split(':',limit=2)
        if(forwardDirection=="Right")
        {
            if(parti[0]=="2")
            {
                println("Sunt Executiv si prelucrez mesajul: ${parti[1]}")
                next2?.handleRequest("Up",messageToBeProcessed)
            }
            else
            {
                println("Transmit mesajul spre subaltern")
                next1?.handleRequest("Right",messageToBeProcessed)
            }
        }
        else if(forwardDirection=="Down")
        {
            println("Transmit mesajul ${parti[1]} spre lantul 2")
            next2?.handleRequest("Down",messageToBeProcessed)
        }
        else if(forwardDirection=="Up")
        {
            println("Raportez succesul la task ul: ${parti[1]}")
            next1?.handleRequest("Up",messageToBeProcessed)
        }
    }
}

class ManagerHandler(var next1: Handler?=null, var next2: Handler?=null):Handler
{
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
    {
        val parti=messageToBeProcessed.split(':',limit=2)
        if(forwardDirection=="Right")
        {
            if(parti[0]=="3")
            {
                println("Sunt Manager si prelucrez mesajul: ${parti[1]}")
                next2?.handleRequest("Up",messageToBeProcessed)
            }
            else
            {
                println("Transmit mesajul spre subaltern")
                next1?.handleRequest("Right",messageToBeProcessed)
            }
        }
        else if(forwardDirection=="Down")
        {
            println("Transmit mesajul ${parti[1]} spre lantul 2")
            next2?.handleRequest("Down",messageToBeProcessed)
        }
        else if(forwardDirection=="Up")
        {
            println("Raportez succesul la task ul: ${parti[1]}")
            next1?.handleRequest("Up",messageToBeProcessed)
        }
    }
}

class HappyWorkerHandler(var next1: Handler?=null, var next2: Handler?=null):Handler
{
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
    {
        val parti=messageToBeProcessed.split(':',limit=2)
        if(forwardDirection=="Right")
        {
            if(parti[0]=="4")
            {
                println("Sunt un muncitor fericit si prelucrez mesajul: ${parti[1]}")
                next2?.handleRequest("Up",messageToBeProcessed)
            }
            else
            {
                println("Transmit mesajul spre subaltern")
                next1?.handleRequest("Right",messageToBeProcessed)
            }
        }
        else if(forwardDirection=="Down")
        {
            println("Transmit mesajul ${parti[1]} spre lantul 2")
            next2?.handleRequest("Down",messageToBeProcessed)
        }
        else if(forwardDirection=="Up")
        {
            println("Raportez succesul la task ul: ${parti[1]}")
            next1?.handleRequest("Up",messageToBeProcessed)
        }
    }
}

class FactoryProducer
{
    fun getFactory(choice: String): AbstractFactory?
    {
        if(choice=="Elite")
        {
            return EliteFactory()
        }
        else if(choice=="HappyWorker")
        {
            return HappyWorkerFactory()
        }
        return null
    }
}

abstract class AbstractFactory
{
    abstract fun getHandler(handler: String): Handler?
}

class EliteFactory: AbstractFactory()
{
    override fun getHandler(handler: String): Handler?
    {
        when (handler) {
            "CEO" -> {
                return CEOHandler()
            }
            "Executive" -> {
                return ExecutiveHandler()
            }
            "Manager" -> {
                return ManagerHandler()
            }
            else -> return null
        }
    }
}

class HappyWorkerFactory : AbstractFactory()
{
    override fun getHandler(handler: String): Handler?
    {
        if(handler=="HappyWorker")
        {
            return HappyWorkerHandler()
        }
        return null
    }
}

fun main()
{
    val fp=FactoryProducer()
    val ef=fp.getFactory("Elite")
    val hf=fp.getFactory("HappyWorker")

    val ceoh1=ef?.getHandler("CEO")
    val ceoh2=ef?.getHandler("CEO")
    val eh1=ef?.getHandler("Executive")
    val eh2=ef?.getHandler("Executive")
    val mh1=ef?.getHandler("Manager")
    val mh2=ef?.getHandler("Manager")
    val hw1=hf?.getHandler("HappyWorker")
    val hw2=hf?.getHandler("HappyWorker")

    (ceoh1 as CEOHandler).next1 = eh1
    ceoh1.next2 = ceoh2

    (eh1 as ExecutiveHandler).next1 = mh1
    eh1.next2 = eh2

    (mh1 as ManagerHandler).next1 = hw1
    mh1.next2 = mh2

    (hw1 as HappyWorkerHandler).next1 = null
    hw1.next2 = hw2

    (hw2 as HappyWorkerHandler).next1 = mh2
    hw2.next2 = hw1

    (mh2 as ManagerHandler).next1 = eh2
    mh2.next2 = mh1

    (eh2 as ExecutiveHandler).next1 = ceoh2
    eh2.next2 = eh1

    (ceoh2 as CEOHandler).next1 = null
    ceoh2.next2 = ceoh1
    ceoh1.handleRequest("Right","4:saracilor")
    mh2.handleRequest("Up","1:sugeti pula")

}
class WrongAge extends Exception
{
    WrongAge(String msg)
    {
        super(msg);
    }
}

class Father
{
    int f_age;
    Father(int f_age) throws WrongAge
    {
        if(f_age<0)
        {
            throw new WrongAge("Father's age cannot be negative");
        }
        this.f_age = f_age;
        System.out.println("Father's age: "+f_age);
    }
}

class Son extends Father
{
    int s_age;
    Son(int f_age,int s_age) throws WrongAge
    {
        super(f_age);
        if(s_age<0)
        {
            throw new WrongAge("Son's age cannot be negative");
        }
        if(s_age>=f_age)
        {
            throw new WrongAge("Sons's age cannot be greater than or equal to father's age");
        }
        this.s_age=s_age;
        System.out.println("Son's age:"+s_age);
    }
}

class exceptions
{
    public static void main(String[] args)
    {
        try
        {
           Son obj1 = new Son(45,20); 
        }
        catch(WrongAge e)
        {
            System.out.println("Exception: "+e);

        }
        try
        {
            Son obj2 = new Son(40,50);
        }
        catch(WrongAge e)
        {
            System.out.println("Exception: "+e);
        }
        try
        {
            Son obj3 = new Son(-30,10);
        }
        catch(WrongAge e)
        {
            System.out.println("Exception: "+e);
        }
    }
}
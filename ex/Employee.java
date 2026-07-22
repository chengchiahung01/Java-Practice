import java.util.*;
import java.io.*;
import java.time.*;
class Employee implements Comparable<Employee>{
	private String account;
	private String password;
	private boolean login = false;
	private String time = "null";
	Employee(){}
	Employee(String account,String password,boolean login,String time)
	{
		this.account=account;
		this.password=password;
		this.login=login;
		this.time=time;
	}
	public int compareTo(Employee e)
	{
		return this.account.compareTo(e.account);
	}
	public static List<Employee> init() throws Exception
	{
		List<Employee> list = new ArrayList<>();
		Scanner sf = new Scanner(new File("account.dbs"));
		sf.nextLine();
		while(sf.hasNextLine())
		{
			String line = sf.nextLine();
			String[] data=line.split("\\s+");
			boolean lo = Boolean.parseBoolean(data[2]);
			Employee em=new Employee(data[0],data[1],lo,data[3]);
			list.add(em);
		}
		sf.close();
		return list;
	}
	public static Map<String,Employee> mapTreeinit()throws Exception
	{
		Map<String,Employee> map = new TreeMap<>();
		Scanner sc = new Scanner(new File("account.dbs"));
		sc.nextLine();
		while(sc.hasNextLine())
		{
			String line = sc.nextLine();
			String[] data = line.split("\\s+");
			boolean iog =Boolean.parseBoolean(data[2]);
			Employee em =new Employee(data[0],data[1],iog,data[3]);
			map.put(data[0],em);
		}
		sc.close();
		return map;
	}
	public String toString()
	{
		return this.account+"\t"+this.password+"\t"+this.login+"\t"+this.time;
	}
	public boolean checkAccount(String account)
	{
		return this.account.equals(account);
	}
	public boolean checkPassword(String password)
	{
		return this.password.equals(password);
	}
	public void logIn()
	{
		this.login = true;
		this.time=LocalTime.now().toString();
		System.out.println(this);
	}
	public void changePassword()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("舊密碼:");
		String cp = sc.next();
		if(this.checkPassword(cp))
		{
			Scanner nc = new Scanner(System.in);
			System.out.println("新密碼:");
			this.password= nc.next();
			System.out.println(this);
		}else
		{
			System.out.println("密碼錯誤");
		}
	}
	public static void main(String... args)throws Exception
	{
		List<Employee> list = new ArrayList<>(init());
		
		for(Employee e:list)
			System.out.println(e);
		
		Set<Employee> st = new TreeSet<>();
		
		for(Employee es : list)
			st.add(es);
		
		for(Employee et:st)
			System.out.println(et);
		
		for(Employee ee:st)
			if(ee.checkAccount("10800001"))
			{	
				ee.logIn();
				break;
			}
		for(Employee cp :st)
			if(cp.checkAccount("10800001"))
			{
				cp.changePassword();
				break;
			}
			
		Map<String,Employee> map=mapTreeinit();
		
		for(Map.Entry<String,Employee> m:map.entrySet())
			System.out.println(m.getValue());
		
		for(String acc:map.keySet())
		{
			Employee e =map.get(acc);
			System.out.println(acc);
		}
		
		if(map.containsKey("10800001"))
		{
			Employee mmm = map.get("10800001");
			mmm.logIn();
		}
		
		for(Map.Entry<String,Employee> m:map.entrySet())
			System.out.println(m.getValue());
	}
}

import java.util.*;
import java.io.*;
class Mountain implements Comparable<Mountain>{
	private String name;
	private int height;
	private String park;
	Mountain(String name,int height,String park)
	{
		this.name = name;
		this.height = height;
		this.park = park;
	}
	Mountain(){}
	public String getName()
	{
		return this.name;
	}
	public int getHeight()
	{
		return this.height;
	}
	public String getPark()
	{
		return this.park;
	}
	public String toString(){
		return this.park+"{"+this.height+"}";
	}
	public int compareTo(Mountain m)
	{
		return this.height - m.height;
	}
	public boolean equals(Object o)
	{
		if(o instanceof Mountain m)
			return this.park.equals(m.park);
		return false;
	}
	public static List<Mountain> init() throws Exception
	{
		List<Mountain> list = new ArrayList<>();
		Scanner scaf = new Scanner(new File("mountains.csv"));
		scaf.nextLine();
		while(scaf.hasNextLine())
		{
			String line = scaf.nextLine();
			String[] data = line.split(",");
			int h = Integer.parseInt(data[1]);
			Mountain m = new Mountain(data[0],h,data[2]);
			list.add(m);
		}
		scaf.close();
		return list;
	}
	public static void main(String... args)throws Exception
	{
		for(Mountain m:init())
			System.out.println(m);
		Collections.sort(init());
	}
	public boolean in(String park)
	{
		return this.park.equals(park);
	}
	public static void heigherThan(int height)throws Exception
	{
		List<Mountain> ms= init();
		
		for(Mountain m : ms)
		{
			if(m.height>height){
				System.out.println(m);
				
			}
		}
	}
	public static void notInNationalPark()throws Exception
	{
		boolean f = false;
		List<Mountain> ms = init();
		int i=0;
		for(Mountain m : ms)
		{
			if(m.park.isEmpty())
			{
				System.out.println(m);
				f=true;
			}
		}
	}
}
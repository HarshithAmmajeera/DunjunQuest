package DunjunQuest;



public class interceptor {

	public static void main(String[] args) {
		int health=100;
		printHealth(health);
		bar(health);
		health=takeDamage(health,30);
		bar(health);
		health=critDamage(health ,10);
		bar(health);
		printHealth(health);
		
	}
	public static void printHealth(int hp) {
		System.out.println("Current HP:"+hp);
	}
	public static int takeDamage(int hp,int dmg)
	{
	  System.out.println("Took "+dmg+" Damage");	
	  hp-=dmg;
			  return Math.max(hp,0);
	}
	public static int critDamage(int hp,int dmg) {
		int crit =dmg*2;
		System.out .println("Critical hit! Took "+crit+" damage!");
		hp-=crit;
		return Math.max(hp,0);
	}
		public static int heal(int hp,int amount) {
			System.out.println("healed"+amount+"HP!");
			hp+=amount;
			return Math.min(hp,100);
		}
	public static void bar(int hp)
	{
		int bars= hp/10;
		System.out.println("HP:[ ");
		for(int i=0;i<bars;i++)
		{
			System.out.println("\n|");
		}
		for(int j=bars;j<10;j++)
		{
		  System.out.println("\n ");	
		}
		System.out.println("]%100");
	}

}


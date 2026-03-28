package p1;
import java.util.Scanner;

class player
{
    int ID, level;
    String name;
    double score;

    public void acceptdata()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Player ID, Name, Score, Level:");
        ID = sc.nextInt();
        name = sc.next();
        score = sc.nextDouble();
        level = sc.nextInt();
    }

    public void displaydata()
    {
        System.out.println(ID + "\t" + name + "\t" + score + "\t" + level);
    }
}

class linearsearchbyid
{
	player lsearch(player[]p,int svalue)
	{
		for(int i=0;i<p.length;i++)
		{
			if(svalue==p[i].ID)
			{
				return p[i];
			}
		}
		return null;
	}
}

class linearsearchbyscore
{
	player ls(player[]p,double score)
	{
		for(int i=0;i<p.length;i++)
		{
			if(score==p[i].score)
				return p[i];
		}
		return null;
	}
}

class rankinglist
{
	void psort(player[]p)
	{
		for(int round=1;round<p.length;round++)
		{
			for(int i=0;i<p.length-round;i++)
			{
				if(p[i].score<p[i+1].score)
				{
					player temp=p[i];
					p[i]=p[i+1];
					p[i+1]=temp;
				}
			}
		}
	}

	void display(player[]p)
	{
		for(int i=0;i<p.length;i++)
		{
			System.out.print((i+1)+"\t"+p[i].ID+"\t"+p[i].name+"\t"+p[i].score+"\t"+p[i].level);
			System.out.println();
		}
	}
}

class newplayer
{
	player data;
	newplayer next;
}

class playerupdate
{
	newplayer head=null,cnode=null,newnode=null;
	rankinglist o=new rankinglist();

	void addplayer(player[]p)
	{
		Scanner sc=new Scanner(System.in);
		String opt;

		o.psort(p);

		for(int i=0;i<p.length;i++)
		{
			newnode=new newplayer();
			newnode.data=p[i];

			if(head==null)
			{
				head=newnode;
				newnode.next=null;
			}
			else
			{
				cnode=head;
				while(cnode.next!=null)
				{
					cnode=cnode.next;
				}
				cnode.next=newnode;
				newnode.next=null;
			}
		}

		System.out.println("1.add newplayer 2.don't add");

		do
		{
			int choice=sc.nextInt();

			if(choice==1)
			{
				newnode=new newplayer();
				newnode.data=new player();

				System.out.println("Enter the data");
				newnode.data.acceptdata();

				if(head==null)
				{
					head=newnode;
					newnode.next=null;
				}
				else
				{
					cnode=head;
					while(cnode.next!=null)
					{
						cnode=cnode.next;
					}

					cnode.next=newnode;
					newnode.next=null;
				}
			}

			else if(choice==2)
			{
				System.out.println("Thank you!");
				break;
			}

			else
			{
				System.out.println("Invalid choice");
			}

			System.out.println("Enter Y/y to add a newplayer");
			opt=sc.next();

		}while(opt.equals("y")||opt.equals("Y"));
	}

	void display()
	{
		if(head==null)
			System.out.println("404 error!");
		else
		{
			cnode=head;
			while(cnode!=null)
			{
				cnode.data.displaydata();
				cnode=cnode.next;
			}
		}
	}

	/* STACK BASED PLAYER SCORE UPDATE */

	void updatestack(player[]p)
	{
		Scanner sc=new Scanner(System.in);
		Stack st=new Stack(p.length);

		System.out.println("Enter Player ID to update score:");
		int id=sc.nextInt();

		boolean found=false;

		for(int i=0;i<p.length;i++)
		{
			if(p[i].ID==id)
			{
				found=true;

				st.push(p[i]);

				System.out.println("Enter new score:");
				double newscore=sc.nextDouble();

				System.out.println("Confirm update true/false:");
				boolean confirm=sc.nextBoolean();

				if(confirm)
				{
					p[i].score=newscore;
					System.out.println("Score updated successfully");
				}
				else
				{
					player old=st.pop();
					p[i]=old;
					System.out.println("Update cancelled. Old score restored");
				}
			}
		}

		if(!found)
		{
			System.out.println("Player not found");
		}
	}
}

/* STACK CLASS */

class Stack
{
	int top,size;
	player stack[];

	Stack(int size)
	{
		this.size=size;
		stack=new player[size];
		top=-1;
	}

	boolean isEmpty()
	{
		return top==-1;
	}

	boolean isFull()
	{
		return top==size-1;
	}

	void push(player p)
	{
		if(isFull())
		{
			System.out.println("Stack Overflow");
		}
		else
		{
			stack[++top]=p;
		}
	}

	player pop()
	{
		if(isEmpty())
		{
			System.out.println("Stack Underflow");
			return null;
		}
		else
		{
			return stack[top--];
		}
	}
}

public class playerdetails
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total no.of players");
        int size = sc.nextInt();

        player[] p = new player[size];

        for(int i = 0; i < size; i++)
        {
            p[i] = new player();
            p[i].acceptdata();
        }

        System.out.println("ID\tName\tScore\tLevel");
        System.out.println("------------------------------------");

        for(int i = 0; i < size; i++)
        {
            p[i].displaydata();
        }

        System.out.println("Do you want to search the player");
        System.out.println("1.YES 2.NO");
        int choice=sc.nextInt();

        if(choice==1)
        {
            System.out.println("1.Search by Player ID\n2.Search by Score");
            int opt=sc.nextInt();

            if(opt==1)
            {
                linearsearchbyid o=new linearsearchbyid();
                System.out.println("Enter the id to search player");
                int id=sc.nextInt();

                player result=o.lsearch(p,id);

                if(result!=null)
                {
                    System.out.println("player found");
                    result.displaydata();
                }
                else
                {
                    System.out.println("Player not found.");
                }
            }

            else if(opt==2)
            {
                linearsearchbyscore obj=new linearsearchbyscore();
                System.out.println("Enter the score");
                double score=sc.nextDouble();

                player result2=obj.ls(p,score);

                if(result2!=null)
                {
                    System.out.println("Player found");
                    result2.displaydata();
                }
                else
                {
                    System.out.println("Player not found");
                }
            }
        }

        rankinglist r=new rankinglist();

        System.out.println("Ranking list is:");
        System.out.println("Rank\tID\tname\tscore\tlevel");

        r.psort(p);
        r.display(p);

        playerupdate obj1=new playerupdate();

        obj1.addplayer(p);

        obj1.display();

        System.out.println("Do you want to update player score?");
        System.out.println("1.YES 2.NO");

        int upd=sc.nextInt();

        if(upd==1)
        {
            obj1.updatestack(p);
        }
        else
        {
            System.out.println("No update performed");
        }
    }
}
import java.util.Scanner;
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = null;
    }
}
class LinkedList
{
	Node head;
	void display()
	{
		if(head==null)
		{
			System.out.println("empty list");
		}
		Node current=head;
		while(current!=null)
		{
			System.out.print(current.data+"->");
			current=current.next;
		}
	}
	void count()
	{
		int c=0;
		Node current=head;
		while(current!=null)
		{
			c++;
			current=current.next;
		}
		System.out.println("The number of nodes is:"+c);
	}
	void check(int val)
	{
		Node current=head;
		while(current!=null)
		{
			if(current.data==val)
			{
				System.out.println("Exist");
				return;
			}
			current=current.next;
		}
		System.out.println("Does not exist");
	}
	void addfirst(int data)
	{
		Node newnode=new Node(data)
		newnode.next=head;
		head=newnode;
	}
	void addlast(int data)
	{
		Node newnode=new Node(data);
		Node current=head;
		if(head==null)
		{
			head=newnode;
			return;
		}
		while(current.next!=null)
		{
			current=current.next;
		}
		current.next=newnode;
	}
	void addpos(int data,int pos)
	{
		Node newnode=new Node(data);
		Node current=head;
		if(head==null)
		{
			head=newnode;
			return;
		}
		for(int i=0;i<pos-1 &&current!=null;i++)
		{
			current=current.next;
		}
		if(current==null)
		{
			System.out.println("Invalid pos");
			return;
		}
		newnode.next=current.next;
		current.next=newnode.next;
	}
	void delfirst()
	{
		if(head==null)
		{
			System.out.println("list empty!");
		}
		head=head.next;
	}
	void dellast()
	{
		if(head==null)
		{
			return;
		}
		if(head.next==null)
		{
			head=null;
			return;
		}
		Node secondlast=head;
		Node last=head.next;
		while(last.next!=null)
		{
			secondlast=secondlast.next;
			last=last.next;
		}
		secondlast.next=null;
	}
	void delpos(int pos)
	{
		if(head==null)
		{
			return;
		}
		if(pos==0)
		{
			head=head.next;
		}
		Node current=head;
		for(int i=0;i<pos-1 &&current!=null;i++)
		{
			current=current.next;
		}
		if(current==null)
		{
			return;
		}
		current.next=current.next.next;
	}
	void reverse()
	{
		Node prev=null;
		Node current=head;
		while(current!=null)
		{
			Node next=current.next;
			current.next=prev;
			prev=current;
			current=next;
		}
		head=prev;
	}
	void nthnodefromend(int n)
	{
		
	}
}
public class Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
    }
}
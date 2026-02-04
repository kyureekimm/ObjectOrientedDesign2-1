import java.util.Scanner;
public class Practice_61 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BankAccount[] b = new BankAccount[3];
		for (int i = 0; i < 3; i++) {
				System.out.print("예금주 이름을 입력하세요: ");
				String owner = sc.next();
				System.out.print("잔고를 입력하세요: ");
				int balance = sc.nextInt();
				
			b[i] = new BankAccount(owner, balance);
		}
		
		/* 위에랑 걍 합침
		for (int i = 0; i < 3; i++) {
			System.out.print("예금주 이름을 입력하세요: ");
			b[i].setOwner(sc.next());
			System.out.print("잔고를 입력하세요: ");
			b[i].setBalance(sc.nextInt());
		}
		*/
		
		System.out.println();
		System.out.println("현재 잔고현황입니다.");
		System.out.println("계좌번호\t계좌주\t잔고");
		for(int i = 0; i < b.length; i++) {
			System.out.println(i + 1 + "\t"+ b[i].toString());
		}
		
		System.out.print("업데이트할 계좌번호를 입력하세요 (종료-0): ");
		int index = sc.nextInt();
		
		
		while(index > 0) {
			System.out.print("원하는 작업을 선택하세요(1-입금/2-출금): ");
			int choose = sc.nextInt();
			
			if (choose == 1) {
				System.out.print("입금액을 입력하세요: ");
				int in = sc.nextInt();
				b[index - 1].deposit(in);
			}
			else if (choose == 2){
				System.out.print("출금액을 입력하세요: ");
				int out = sc.nextInt();
				try {
					b[index - 1].withdraw(out);
				}
				catch(NegativeBalanceException e) {
					System.out.println("입력된 금액이 잘못되었습니다. 다시 입력하세요.");
				}
			}
			
			System.out.println("현재 잔고현황입니다.");
			System.out.println("계좌번호\t계좌주\t잔고");
			for(int i = 0; i < b.length; i++) {
				System.out.println(i + 1 + "\t"+ b[i].toString());
			}
			
			
			System.out.print("업데이트할 계좌번호를 입력하세요 (종료-0): ");
			 index = sc.nextInt();
		}
		System.out.println("프로그램을 종료합니다.");
		sc.close();
	
	}

}

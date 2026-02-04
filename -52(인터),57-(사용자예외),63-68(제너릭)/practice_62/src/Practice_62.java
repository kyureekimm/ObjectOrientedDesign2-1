import java.util.Scanner;
public class Practice_62 {
	//사용자에게 계좌정보 입력받아 배열에 저장
	private static void getAccInfo(Scanner scan, BankAccount[] ba) {
		int i = 0;
		System.out.print("잔고를 입력하세요: ");
		int balance = scan.nextInt();
		ba[i].setBalance(balance);
		i++;
	}
	
	//배열에 저장된 현재 계좌상황을 화면에 출력
	private static void printAccInfo(BankAccount[] ba) {
		System.out.println("계좌번호\t계좌주\t잔고");
		for(int i = 0; i < ba.length; i++) {
			System.out.println(i + 1 + "\t"+ ba[i].toString());
		}
	}
	
	//사용자에게 계좌번호 입력받아서 리턴
	private static int getAccNum(Scanner scan) throws NoSuchAccountException{
		int accInfo = scan.nextInt();
		
		if (accInfo > 3) {
			NoSuchAccountException e = new NoSuchAccountException();
			throw(e);
		}
		return accInfo;
	}
	//사용자에게 작업번호 입력받아서 리턴
	private static int getOperationNum(Scanner scan) throws NoSuchOperationException{
		int num = scan.nextInt();
		
		if (!(num == 1 || num == 2)) {
			NoSuchOperationException e = new NoSuchOperationException();
			throw(e);
		}
		return num;
	}

	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BankAccount[] b = new BankAccount[3];
		for (int i = 0; i < 3; i++) {
			System.out.print("예금주 이름을 입력하세요: ");
			String owner = sc.next();
			getAccInfo(sc, b);
				
			b[i].setOwner(owner);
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
		printAccInfo(b);
		
		try {
		System.out.print("업데이트할 계좌번호를 입력하세요 (종료-0): ");
		int index = getAccNum(sc);
		
		
		while(index > 0) {
			System.out.print("원하는 작업을 선택하세요(1-입금/2-출금): ");
			int choose = getOperationNum(sc);
			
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
			printAccInfo(b);
			
			
			System.out.print("업데이트할 계좌번호를 입력하세요 (종료-0): ");
			 index = sc.nextInt();
		}
		} 
		catch(NoSuchAccountException e) {
			System.out.println("잘못된 계좌번호 입니다. 다시 입력하세요..");
		}
		catch(NoSuchOperationException e) {
			System.out.println("잘못된 작업입니다. 다시 입력하세요.");
		}
		
		System.out.println("프로그램을 종료합니다.");
		sc.close();
	
	}

}

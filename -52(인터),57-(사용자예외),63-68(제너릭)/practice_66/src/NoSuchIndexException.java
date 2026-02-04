@SuppressWarnings("serial")
class NoSuchIndexException extends Exception{
    public NoSuchIndexException() {
        super("인덱스가 범위를 벗어났습니다 >> ");
    }
}
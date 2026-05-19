interface IRefundableTx {
    void processRefund();
}

abstract class BasePayment {
    protected double txAmount;

    public BasePayment(double txAmount) {
        this.txAmount = txAmount;
    }

    public abstract void executePayment();

    public void printTxAmount() {
        System.out.println("Số tiền giao dịch: " + this.txAmount + " VNĐ");
    }
}

class CashTransaction extends BasePayment {

    public CashTransaction(double txAmount) {
        super(txAmount);
    }

    @Override
    public void executePayment() {
        System.out.println("Thực hiện thanh toán bằng Tiền mặt.");
    }
}

class CardTransaction extends BasePayment implements IRefundableTx {

    public CardTransaction(double txAmount) {
        super(txAmount);
    }

    @Override
    public void executePayment() {
        System.out.println("Thực hiện thanh toán qua Thẻ tín dụng.");
    }

    @Override
    public void processRefund() {
        System.out.println("Đang xử lý hoàn tiền " + this.txAmount + " VNĐ về Thẻ tín dụng...");
    }
}

class WalletTransaction extends BasePayment implements IRefundableTx {

    public WalletTransaction(double txAmount) {
        super(txAmount);
    }

    @Override
    public void executePayment() {
        System.out.println("Thực hiện thanh toán qua Ví điện tử (Momo/ZaloPay).");
    }

    @Override
    public void processRefund() {
        System.out.println("Đang xử lý hoàn tiền " + this.txAmount + " VNĐ về Ví điện tử...");
    }
}

// Lớp Main chạy chương trình
public class MainPayment {
    public static void main(String[] args) {
        BasePayment[] transactionList = new BasePayment[3];

        transactionList[0] = new CashTransaction(150000);
        transactionList[1] = new CardTransaction(500000);
        transactionList[2] = new WalletTransaction(250000);

        for (BasePayment tx : transactionList) {
            tx.printTxAmount();
            tx.executePayment();

            if (tx instanceof IRefundableTx) {
                ((IRefundableTx) tx).processRefund();
            } else {
                System.out.println("Giao dịch này không hỗ trợ hoàn tiền tự động.");
            }
        }
    }
}
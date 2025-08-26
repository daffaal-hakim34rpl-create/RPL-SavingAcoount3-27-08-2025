public class AccountTest3 {
    public static void main(String[] args) {
        SavingAccount2 sa1 = new SavingAccount2();
        System.out.println("---Transaksi DancoexMin---");
        sa1.name = "DancoexMin";
        sa1.deposit(5000);
        sa1.balance += sa1.calcInterest();
        sa1.withdraw(200);
        System.out.println("Saldo Setelah : "+sa1.balance);

        System.out.println();

        SavingAccount2 sa2 = new SavingAccount2();
        System.out.println("---Transaksi Kakak HakimDa---");
        sa2.name = "HakimDa";
        sa2.deposit(10000);
        sa2.balance += sa1.calcInterest();
        sa2.withdraw(500);
        System.out.println("Saldo Setelah : "+sa2.balance);

        System.out.println();

        System.out.println("---Tabungan Kakak HakimDa---");
        // Buat objek dari BondTabungan
        bond bond = new bond();

        // Set jangka waktu (misalnya 12 bulan)
        bond.setTermAndRate(48);

        // Cetak saldo awal
        System.out.println("Saldo awal: $" + bond.balance);
        System.out.println("Nama nasabah: " + bond.name);
        System.out.println("Rate per bulan: " + bond.rate);
        System.out.println("Jangka waktu: " + bond.term + " bulan");
        System.out.println("--------------------------------");

        // Simulasikan bunga setiap bulan
        for (int i = 2; i < bond.term; i++) {
            bond.earnInterest();

        }
    }
}

//end class AccountTest3
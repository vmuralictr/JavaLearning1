class Task implements Runnable {
    private String name;

    Task(String name) {
        this.name = name;
    }
    @Override
    public void run() {
        for (int i=0; i<3; i++) {
            System.out.println(name+" "+i);
        }
    }
}

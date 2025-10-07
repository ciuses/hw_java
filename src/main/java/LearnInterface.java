public class LearnInterface {
    public static void main(String[] args) {
        MyTask test_task = new MyTask();
        test_task.start();
        test_task.stop();
    }
}


interface Task {
    /**
     * Запускает синхронизацию
     */
    void start();
    /**
     * Останавливает синхронизацию
     */
    void stop();
}

class MyTask implements Task {

    @Override
    public void start() {
        System.out.println("Тут старт");
    }

    @Override
    public void stop() {
        System.out.println("Тут стоп");
    }
}




import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    private Boolean myStatus = Boolean.TRUE;

    @Override
    public void start() {

        ArrayList<Path> myFilo1 = new ArrayList<>();

        String myPathA = "C:\\kr\\python_code\\java\\hw_1_base_java\\file_dir\\dir_a";
        String myPathB = "C:\\kr\\python_code\\java\\hw_1_base_java\\file_dir\\dir_b";


        try (Stream<Path> paths = Files.walk(Paths.get(myPathA))) {
            myFilo1 = paths.filter(Files::isRegularFile).collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Папка а: " + myFilo1);

        try {
            for (Path filo : myFilo1) {
//                TimeUnit.SECONDS.sleep(25);
                if (myStatus) {
                    Path name = filo.getFileName();
                    System.out.println("Копирую файл: " + name + " в папку " + myPathB);
                    Files.copy(filo, Paths.get(myPathB + '\\' + name), StandardCopyOption.REPLACE_EXISTING);
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void stop() {
        System.out.println("Тут стоп");
        this.myStatus = Boolean.FALSE;
    }
}




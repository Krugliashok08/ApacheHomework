import Code.Task;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.impl.client.HttpClientBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.assertj.core.api.Assertions.assertThat;

public class ApacheHomeworkDelete {
    private final static String URL = "https://todo-app-sky.herokuapp.com/";
    private HttpClient httpClient;
    private ToDoHelper toDoHelper;

    @BeforeEach
    public void setUp() {
        httpClient = HttpClientBuilder.create().build();
        toDoHelper = new ToDoHelper();
    }

    @Test
    public void deleteTaskCode200() throws IOException {
        int createdTaskId = toDoHelper.createTask(new Task("111", true));

        HttpDelete httpDelete = new HttpDelete(URL + "/" + createdTaskId);
        HttpResponse httpResponse = httpClient.execute(httpDelete);
        int code = httpResponse.getStatusLine().getStatusCode();
        assertThat(code).isEqualTo(HttpCode.OK);
    }
}

import Code.Task;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
public class ApacheHomeworkUpdate {
    private final static String URL = "https://todo-app-sky.herokuapp.com/";
    private HttpClient httpClient;
    private ToDoHelper toDoHelper;
    private final String TITLE = "New";
    private int createdTaskId;

    @BeforeEach
    public void setUp() {
        httpClient = HttpClientBuilder.create().build();
        toDoHelper = new ToDoHelper();
    }

    @AfterEach
    public void tearDown() throws IOException {
        toDoHelper.deleteTask(createdTaskId);
    }

    @Test
    public void updateTaskCode200() throws IOException {
        createdTaskId = toDoHelper.createTask(new Task("BeforeUpdate", true));

        HttpPatch httpPatch = new HttpPatch(URL + "/" + createdTaskId);
        StringEntity stringEntity = prepareTask();
        httpPatch.setEntity(stringEntity);
        HttpResponse httpResponse = httpClient.execute(httpPatch);

        int code = httpResponse.getStatusLine().getStatusCode();
        assertThat(code).isEqualTo(HttpCode.OK);

        HttpGet httpGet = new HttpGet(URL);
        HttpResponse response = httpClient.execute(httpGet);

        ObjectMapper objectMapper = new ObjectMapper();
        String stringBody = EntityUtils.toString(response.getEntity());
        Task[] tasks = objectMapper.readValue(stringBody, Task[].class);

        assertThat(tasks).anyMatch((task) -> task.getTitle().equals(TITLE));
    }

    private StringEntity prepareTask() throws JsonProcessingException {
        Task task = new Task(TITLE);
        ObjectMapper objectMapper = new ObjectMapper();
        String myContent = objectMapper.writeValueAsString(task);
        return new StringEntity(myContent, ContentType.APPLICATION_JSON);
    }
}


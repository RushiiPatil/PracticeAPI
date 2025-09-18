package org.example;
import java.util.List;

public class Courses {
    private List<automation> webAutomation;
    private List<api> api;
    private List<mobile> mobile;

    public List<automation> getWebAutomation() {
        return webAutomation;
    }

    public void setWebAutomation(List<automation> webAutomation) {
        this.webAutomation = webAutomation;
    }

    public List<api> getApi() {
        return api;
    }

    public void setApi(List<api> api) {
        this.api = api;
    }

    public List<mobile> getMobile() {
        return mobile;
    }

    public void setMobile(List<mobile> mobile) {
        this.mobile = mobile;
    }
}

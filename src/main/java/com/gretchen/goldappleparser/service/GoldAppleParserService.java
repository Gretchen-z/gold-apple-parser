package com.gretchen.goldappleparser.service;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Duration;

@Service
public class GoldAppleParserService {

    @Value("${goldapple.service.uri}")
    String gaUrl;

    public void parseItems() throws IOException {
        // Настройка WebDriver с использованием WebDriverManager для загрузки драйвера
        WebDriverManager.chromedriver().setup();

        // Запуск Chrome с необходимыми настройками
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Для безголового режима (если нужно)
        WebDriver driver = new ChromeDriver(options);

        // Открытие страницы
        driver.get(gaUrl);

        // Явное ожидание загрузки страницы (например, если элементы динамические)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("body > div#__nuxt > div#__layout > div.-zfmr > " +
                        "main.IXTKG > div.lkFDO > div.XR3y0 > div._7c9rS > div.DOXoP.kins-.EAsMJ.azn1")));

        // Получаем HTML-источник страницы после рендеринга
        String pageSource = driver.getPageSource();

        // Используем Jsoup для парсинга HTML
        Document mainPage = Jsoup.parse(pageSource);

        // Ищем элемент с использованием CSS-селектора
        var element = mainPage.select("body > div#__nuxt > div#__layout > div.-zfmr > main.IXTKG > " +
                "div.lkFDO > div.XR3y0 > div._7c9rS > div.DOXoP.kins-.EAsMJ.azn1");
        System.out.println(element);

        // Закрытие браузера
        driver.quit();
    }

//    public void parseItems() throws IOException {
//        Document mainPage = Jsoup.connect("https://goldapple.ru/")
//                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
//                .header( "Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8")
//                .header("Accept-Encoding", "gzip, deflate, br")
//                .header("Connection", "keep-alive")
//                .header("Accept-Language", "en-US,en;q=0.9,ru;q=0.8")
//                .cookies(new HashMap<>())
//                .timeout(10000)
//                .get();
//        var element = mainPage.select("body > div#__nuxt > div#__layout > div.-zfmr > main.IXTKG > " +
//                "div.lkFDO > div.XR3y0 > div._7c9rS > div.DOXoP.kins-.EAsMJ.azn1");
//        System.out.println(element);
//    }
}

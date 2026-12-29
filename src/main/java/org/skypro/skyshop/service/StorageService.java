package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;
import org.skypro.skyshop.model.search.Searchable;
import java.util.ArrayList;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class StorageService {

    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        products = new HashMap<>();
        articles = new HashMap<>();

        fillStorage();
    }

    private void fillStorage() {

        Product phone = new SimpleProduct(
                UUID.randomUUID(), "Телефон", 50000
        );

        Product laptop = new SimpleProduct(
                UUID.randomUUID(), "Ноутбук", 80000
        );

        Product headphones = new DiscountedProduct(
                UUID.randomUUID(), "Наушники", 5000, 20
        );

        Product mouse = new DiscountedProduct(
                UUID.randomUUID(), "Мышка", 2000, 10
        );

        Product keyboard = new FixPriceProduct(
                UUID.randomUUID(), "Клавиатура"
        );

        products.put(phone.getId(), phone);
        products.put(laptop.getId(), laptop);
        products.put(headphones.getId(), headphones);
        products.put(mouse.getId(), mouse);
        products.put(keyboard.getId(), keyboard);

        Article article1 = new Article(
                UUID.randomUUID(),
                "Как выбрать телефон",
                "Телефон должен иметь хорошую камеру."
        );

        Article article2 = new Article(
                UUID.randomUUID(),
                "Аксессуары для телефона",
                "Телефон можно дополнить чехлом."
        );

        Article article3 = new Article(
                UUID.randomUUID(),
                "Обзор телефона",
                "Телефон хороший. Телефон быстрый."
        );

        Article article4 = new Article(
                UUID.randomUUID(),
                "Телефон Б",
                "Описание второй модели."
        );

        Article article5 = new Article(
                UUID.randomUUID(),
                "Телефон А",
                "Описание первой модели."
        );

        articles.put(article1.getId(), article1);
        articles.put(article2.getId(), article2);
        articles.put(article3.getId(), article3);
        articles.put(article4.getId(), article4);
        articles.put(article5.getId(), article5);
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> searchables = new ArrayList<>();

        searchables.addAll(products.values());
        searchables.addAll(articles.values());

        return searchables;
    }
}
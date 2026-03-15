package com.geoxify.logic;

import com.geoxify.model.Transaction;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonHandler {
    private static final String FILE_PATH = "data/transactions.json";

    public void saveTransactions(List<Transaction> transactions) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(transactions, bw);
        } catch (IOException e) {
            System.out.println("Error saving transactions to file");
        }
    }

    public List<Transaction> loadTransactions() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            Type listType = new TypeToken<ArrayList<Transaction>>() {
            }.getType();
            List<Transaction> loadedList = new Gson().fromJson(br, listType);
            if (loadedList != null) {
                return loadedList;
            }
        } catch (IOException e) {
            System.out.println("Error loading transactions from file");
        }

        return new ArrayList<>();
    }
}

package com.aryan.bhfl.service;

import com.aryan.bhfl.dto.RequestDTO;
import com.aryan.bhfl.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlServiceInterface {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        String allLetters = "";

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);

                sum = sum + num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allLetters = allLetters + item;

            } else {

                specialCharacters.add(item);
            }
        }

        String concatString = createAlternateCaps(allLetters);

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // CHANGE THESE
        response.setUser_id("aryan_thorat_10062026");
        response.setEmail("your_email@gmail.com");
        response.setRoll_number("YOUR_ROLL_NO");

        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));
        response.setConcat_string(concatString);

        return response;
    }

    private String createAlternateCaps(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        String result = "";

        for (int i = 0; i < reversed.length(); i++) {

            char ch = reversed.charAt(i);

            if (i % 2 == 0) {
                result = result + Character.toUpperCase(ch);
            } else {
                result = result + Character.toLowerCase(ch);
            }
        }

        return result;
    }
}
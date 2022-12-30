package com.example.aaaaa;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.aaaaa.databinding.FragmentQ2Binding;


public class Q2Fragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM = "param";
    private static final String ARG_PARAM2 = "param2";
    private static final String ARG_PARAM3 = "param3";
    private static final String ARG_PARAM4 = "param4";
    private static final String ARG_PARAM5 = "param5";
    private static final String ARG_PARAM6 = "param6";
    private static final String ARG_PARAM7 = "param7";
    private static final String ARG_PARAM8 = "param8";
    private static final String ARG_PARAM9 = "param9";

    // TODO: Rename and change types of parameters
    private String mParam1;

    public Q2Fragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static Q2Fragment newInstance(int id, String title, String answer_1, String answer_2, String answer_3, String answer_4, String true_answer, String hint, int points, int duration) {
        Q2Fragment fragment = new Q2Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, title);
        args.putInt(ARG_PARAM, id);
        args.putString(ARG_PARAM2, answer_1);
        args.putString(ARG_PARAM3, answer_2);
        args.putString(ARG_PARAM4, answer_3);
        args.putString(ARG_PARAM5, answer_4);
        args.putString(ARG_PARAM6, true_answer);
        args.putString(ARG_PARAM7, hint);
        args.putInt(ARG_PARAM8, points);
        args.putInt(ARG_PARAM9, duration);
        fragment.setArguments(args);
        return fragment;
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        FragmentQ2Binding binding = FragmentQ2Binding.inflate(getLayoutInflater());
    return binding.getRoot();
    }
}
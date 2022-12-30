package com.example.aaaaa.Other;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;


import com.example.aaaaa.Q1Fragment;
import com.example.aaaaa.Q2Fragment;
import com.example.aaaaa.Q3Fragment;
import com.example.aaaaa.RoomDatabase.Questions;
import com.example.aaaaa.app.PatternName;

import java.util.ArrayList;

public class TabAdapter extends FragmentStateAdapter {

    ArrayList<Fragment> fragments;

    public TabAdapter(@NonNull FragmentActivity fragmentActivity , ArrayList<Fragment> fragments) {
        super(fragmentActivity);
        this.fragments=fragments;

    }




    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragments.get(position);
    }

    @Override
    public int getItemCount() {
        return fragments.size();
    }
}

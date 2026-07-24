package com.example.quizapp.adapters;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.*;

public class HistoryAdapter extends ArrayAdapter<String> {
    private final Context context;
    private final List<String> values;

    public HistoryAdapter(Context context, List<String> values) {
        super(context, android.R.layout.simple_list_item_1, values);
        this.context = context;
        this.values = values;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View rowView = inflater.inflate(android.R.layout.simple_list_item_1, parent, false);
        TextView textView = rowView.findViewById(android.R.id.text1);
        textView.setText(values.get(position));
        return rowView;
    }
}

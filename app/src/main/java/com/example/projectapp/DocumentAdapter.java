package com.example.projectapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class DocumentAdapter extends BaseAdapter {

    private Context context;
    private List<String> documentList;

    public DocumentAdapter(Context context, List<String> documentList) {
        this.context = context;
        this.documentList = documentList;
    }

    @Override
    public int getCount() {
        return documentList.size();
    }

    @Override
    public Object getItem(int position) {
        return documentList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.document_list_item, parent, false);
        }

        TextView documentNameTextView = convertView.findViewById(R.id.documentNameTextView);
        documentNameTextView.setText(documentList.get(position));

        return convertView;
    }
}

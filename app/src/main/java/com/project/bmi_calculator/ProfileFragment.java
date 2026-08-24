package com.project.bmi_calculator;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProfileFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProfileFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ProfileFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ProfileFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ProfileFragment newInstance(String param1, String param2) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }


    String name;
    int age;
    int weight;
    int heightFt;
    int heightIn;
    double bmi;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle bundle = getArguments();
        /*
         * getArguments() retrieves the Bundle that was
         * previously attached to this Fragment using:
         *
         * profileFragment.setArguments(bundle);
         */
        if (bundle != null) {
            name = bundle.getString("name");
            age = bundle.getInt("age");
            weight = bundle.getInt("weight");
            heightFt = bundle.getInt("heightFt");
            heightIn = bundle.getInt("heightIn");
            bmi = bundle.getDouble("bmi");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
         //Inflate fragment_profile.xml.

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView txtName = view.findViewById(R.id.txtName);

        TextView txtAge = view.findViewById(R.id.txtAge);

        TextView txtWeight = view.findViewById(R.id.txtWeight);

        TextView txtHeight = view.findViewById(R.id.txtHeight);

        TextView txtBmi = view.findViewById(R.id.txtBmi);

        txtName.setText(name);
        txtAge.setText("Age: " + age);
        txtWeight.setText("Weight: " + weight + " kg");
        txtHeight.setText("Height: " + heightFt + "'" + heightIn + "\"");
        txtBmi.setText(String.format("BMI: %.2f", bmi));

        return view;
    }
}
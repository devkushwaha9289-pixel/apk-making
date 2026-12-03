package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class NotificationDetailsActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private boolean testMode = false;
	private String unityGameID = "";
	private String placementId = "";
	private String url = "";
	private String target = "";
	
	private LinearLayout main_layout;
	private LinearLayout main_multi_layout;
	private LinearLayout buttom_bar_layout;
	private ScrollView ScrollView1;
	private LinearLayout LinearLayout5;
	private ImageView ImageView3;
	private LinearLayout linear2;
	private TextView txt_title;
	private TextView txt_date;
	private TextView textview1;
	private TextView txt_view_more;
	
	private TimerTask tim;
	private DatabaseReference noti = _firebase.getReference("notification");
	private ChildEventListener _noti_child_listener;
	private TimerTask t;
	private Intent i = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.notification_details);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		main_layout = findViewById(R.id.main_layout);
		main_multi_layout = findViewById(R.id.main_multi_layout);
		buttom_bar_layout = findViewById(R.id.buttom_bar_layout);
		ScrollView1 = findViewById(R.id.ScrollView1);
		LinearLayout5 = findViewById(R.id.LinearLayout5);
		ImageView3 = findViewById(R.id.ImageView3);
		linear2 = findViewById(R.id.linear2);
		txt_title = findViewById(R.id.txt_title);
		txt_date = findViewById(R.id.txt_date);
		textview1 = findViewById(R.id.textview1);
		txt_view_more = findViewById(R.id.txt_view_more);
		
		buttom_bar_layout.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				try {
					i.setAction(Intent.ACTION_VIEW);
					i.setData(Uri.parse(url));
					startActivity(i);
				} catch (Exception e) {
					
				}
			}
		});
		
		_noti_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.get("key").toString().equals(getIntent().getStringExtra("key"))) {
					txt_title.setText(_childValue.get("head").toString());
					txt_date.setText(_childValue.get("time").toString());
					textview1.setText(_childValue.get("msg").toString());
					if (!_childValue.get("img").toString().equals("")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("img").toString())).into(ImageView3);
					}
					if (_childValue.containsKey("target") && _childValue.containsKey("URL")) {
						url = _childValue.get("URL").toString();
						target = _childValue.get("target").toString();
					}
					if ("0".equals(target)) {
						buttom_bar_layout.setVisibility(View.VISIBLE);
					} else {
						buttom_bar_layout.setVisibility(View.GONE);
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		noti.addChildEventListener(_noti_child_listener);
	}
	
	private void initializeLogic() {
		buttom_bar_layout.setVisibility(View.GONE);
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	public void _loadingdialog(final boolean _ifShow, final String _title) {
		if (_ifShow) {
			if (prog == null){
				prog = new ProgressDialog(this);
				prog.setMax(100);
				prog.setIndeterminate(true);
				prog.setCancelable(false);
				prog.setCanceledOnTouchOutside(false);
			}
			prog.setMessage(_title);
			prog.show();
			
		} else {
			if (prog != null){
				prog.dismiss();
			}
			
			
		}
	} private ProgressDialog prog; {
		
		
	}
	
	
	public void _shape(final double _top1, final double _top2, final double _bottom2, final double _bottom1, final String _inside_color, final String _side_color, final double _side_size, final View _view) {
		
	}
	
	
	public void _ui() {
		
	}
	
}
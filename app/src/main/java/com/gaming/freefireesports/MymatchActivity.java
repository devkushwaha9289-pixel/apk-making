package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class MymatchActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private double n1 = 0;
	private HashMap<String, Object> map2 = new HashMap<>();
	private double n2 = 0;
	private HashMap<String, Object> map3 = new HashMap<>();
	private double n3 = 0;
	private String unityGameID = "";
	private String placementId = "";
	private boolean testMode = false;
	private double n = 0;
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap3 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap4 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap5 = new ArrayList<>();
	private ArrayList<String> liststring = new ArrayList<>();
	private ArrayList<String> joinedmatches = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear2;
	private LinearLayout tablayout;
	private LinearLayout linear3;
	private TextView textview4;
	private TabLayout TabLayout1;
	private LinearLayout linear_empty;
	private LinearLayout main;
	private ImageView imageview3;
	private TextView h_1;
	private TextView h_2;
	private LinearLayout lay1;
	private LinearLayout lay2;
	private LinearLayout lay3;
	private ListView listview1;
	private ListView listview2;
	private ListView listview3;
	
	private Intent watchintent = new Intent();
	private Intent i = new Intent();
	private TimerTask t;
	private FirebaseAuth fauth;
	private OnCompleteListener<AuthResult> _fauth_create_user_listener;
	private OnCompleteListener<AuthResult> _fauth_sign_in_listener;
	private OnCompleteListener<Void> _fauth_reset_password_listener;
	private OnCompleteListener<Void> fauth_updateEmailListener;
	private OnCompleteListener<Void> fauth_updatePasswordListener;
	private OnCompleteListener<Void> fauth_emailVerificationSentListener;
	private OnCompleteListener<Void> fauth_deleteUserListener;
	private OnCompleteListener<Void> fauth_updateProfileListener;
	private OnCompleteListener<AuthResult> fauth_phoneAuthListener;
	private OnCompleteListener<AuthResult> fauth_googleSignInListener;
	private DatabaseReference User = _firebase.getReference("match");
	private ChildEventListener _User_child_listener;
	private DatabaseReference All = _firebase.getReference("Matches");
	private ChildEventListener _All_child_listener;
	private TimerTask t2;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.mymatch);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear2 = findViewById(R.id.linear2);
		tablayout = findViewById(R.id.tablayout);
		linear3 = findViewById(R.id.linear3);
		textview4 = findViewById(R.id.textview4);
		TabLayout1 = findViewById(R.id.TabLayout1);
		linear_empty = findViewById(R.id.linear_empty);
		main = findViewById(R.id.main);
		imageview3 = findViewById(R.id.imageview3);
		h_1 = findViewById(R.id.h_1);
		h_2 = findViewById(R.id.h_2);
		lay1 = findViewById(R.id.lay1);
		lay2 = findViewById(R.id.lay2);
		lay3 = findViewById(R.id.lay3);
		listview1 = findViewById(R.id.listview1);
		listview2 = findViewById(R.id.listview2);
		listview3 = findViewById(R.id.listview3);
		fauth = FirebaseAuth.getInstance();
		
		TabLayout1.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
			@Override
			public void onTabSelected(TabLayout.Tab tab) {
				final int _position = tab.getPosition();
				if (_position == 0) {
					main.setVisibility(View.VISIBLE);
					if (map.isEmpty()) {
						linear_empty.setVisibility(View.VISIBLE);
						lay1.setVisibility(View.GONE);
						lay2.setVisibility(View.GONE);
						lay3.setVisibility(View.GONE);
						h_1.setText("No Ongoing Matches !");
						h_2.setText("You haven't yet participated in any match. Hurry up...                       Participate to win huge...");
					} else {
						linear_empty.setVisibility(View.GONE);
						lay1.setVisibility(View.VISIBLE);
						lay2.setVisibility(View.GONE);
						lay3.setVisibility(View.GONE);
					}
				}
				if (_position == 1) {
					if (map2.isEmpty()) {
						linear_empty.setVisibility(View.VISIBLE);
						lay1.setVisibility(View.GONE);
						lay2.setVisibility(View.GONE);
						lay3.setVisibility(View.GONE);
						h_1.setText("No Upcoming Matches !");
						h_2.setText("You haven't yet participated in any match. Hurry up...                       Participate to win huge...");
					} else {
						linear_empty.setVisibility(View.GONE);
						lay1.setVisibility(View.GONE);
						lay2.setVisibility(View.VISIBLE);
						lay3.setVisibility(View.GONE);
					}
				}
				if (_position == 2) {
					if (map3.isEmpty()) {
						linear_empty.setVisibility(View.VISIBLE);
						lay1.setVisibility(View.GONE);
						lay2.setVisibility(View.GONE);
						lay3.setVisibility(View.GONE);
						h_1.setText("No Completed Matches !");
						h_2.setText("You haven't yet participated in any match. Hurry up...                       Participate to win huge...");
					} else {
						linear_empty.setVisibility(View.GONE);
						lay1.setVisibility(View.GONE);
						lay2.setVisibility(View.GONE);
						lay3.setVisibility(View.VISIBLE);
					}
				}
			}
			
			@Override
			public void onTabUnselected(TabLayout.Tab tab) {
				final int _position = tab.getPosition();
				
			}
			
			@Override
			public void onTabReselected(TabLayout.Tab tab) {
				final int _position = tab.getPosition();
				
			}
		});
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				
				return true;
			}
		});
		
		listview2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				
			}
		});
		
		listview3.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				
			}
		});
		
		_User_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("email")) {
					if (_childValue.get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
						if (_childValue.containsKey("match key")) {
							liststring.add(_childValue.get("match key").toString());
						}
					}
				} else {
					
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("email")) {
					if (_childValue.get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
						if (_childValue.containsKey("match key")) {
							liststring.add(_childValue.get("match key").toString());
						}
					}
				} else {
					
				}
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
		User.addChildEventListener(_User_child_listener);
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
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
		All.addChildEventListener(_All_child_listener);
		
		fauth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		fauth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_fauth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		_loadingdialog(true, "Loading....");
		_mymatch();
		lay2.setVisibility(View.VISIBLE);
		lay1.setVisibility(View.GONE);
		lay3.setVisibility(View.GONE);
		linear_empty.setVisibility(View.GONE);
		_list2();
		_list1();
		_list3();
		listview1.setSelector(android.R.color.transparent);
		listview2.setSelector(android.R.color.transparent);
		listview3.setSelector(android.R.color.transparent);
		listview1.setVerticalScrollBarEnabled(false);
		listview2.setVerticalScrollBarEnabled(false);
		listview3.setVerticalScrollBarEnabled(false);
		textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/facebooksans.ttf"), 0);
		TabLayout1.addTab(TabLayout1.newTab().setText("𝙊𝙣𝙜𝙤𝙞𝙣𝙜 "));
		TabLayout1.addTab(TabLayout1.newTab().setText("𝙐𝙥𝙘𝙤𝙢𝙞𝙣𝙜 "));
		TabLayout1.addTab(TabLayout1.newTab().setText("𝙍𝙚𝙨𝙪𝙡𝙩 "));
		TabLayout1.setTabTextColors(0xFFFFFFFF, 0xFFFFFFFF);
		TabLayout1.setSelectedTabIndicatorColor(0xFFFFFFFF);
		if (TabLayout1.getTabCount() > 1) {
			TabLayout1.getTabAt(1).select();
		}
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			final Window window = MymatchActivity.this.getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(0xFF031D38);
		}
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	@Override
	public void onStart() {
		super.onStart();
		
	}
	public void _Icon_Colour(final ImageView _iconview, final String _colour) {
		_iconview.getDrawable().setColorFilter(Color.parseColor(_colour), PorterDuff.Mode.SRC_IN);
	}
	
	
	public void _shape(final double _top1, final double _top2, final double _bottom2, final double _bottom1, final String _inside_color, final String _side_color, final double _side_size, final View _view) {
		Double tlr = _top1;
		Double trr = _top2;
		Double blr = _bottom2;
		Double brr = _bottom1;
		Double sw = _side_size;
		android.graphics.drawable.GradientDrawable s = new android.graphics.drawable.GradientDrawable();
		s.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
		s.setCornerRadii(new float[] {tlr.floatValue(),tlr.floatValue(), trr.floatValue(),trr.floatValue(), blr.floatValue(),blr.floatValue(), brr.floatValue(),brr.floatValue()}); 
		
		s.setColor(Color.parseColor(_inside_color));
		s.setStroke(sw.intValue(), Color.parseColor(_side_color));
		_view.setBackground(s);
	}
	
	
	public void _Round(final double _one, final double _two, final double _three, final double _four, final String _colour, final View _view) {
		Double left_top = _one;
		Double right_top = _two;
		Double left_bottom = _three;
		Double right_bottom = _four;
		android.graphics.drawable.GradientDrawable s = new android.graphics.drawable.GradientDrawable();
		s.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
		s.setCornerRadii(new float[] {left_top.floatValue(),left_top.floatValue(), right_top.floatValue(),right_top.floatValue(), left_bottom.floatValue(),left_bottom.floatValue(), right_bottom.floatValue(),right_bottom.floatValue()});
		s.setColor(Color.parseColor(_colour));
		_view.setBackground(s);
	}
	
	
	public void _setProgressBarColor(final ProgressBar _progressbar, final String _color) {
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			_progressbar.getIndeterminateDrawable().setColorFilter(Color.parseColor(_color), PorterDuff.Mode.SRC_IN);
		}
	}
	
	
	public void _list1() {
		map.clear();
		listmap.clear();
		listmap1.clear();
		All.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				n1 = 0;
				for(int _repeat327 = 0; _repeat327 < (int)(listmap.size()); _repeat327++) {
					if (listmap.get((int)n1).get("category").toString().equals(getIntent().getStringExtra("category"))) {
						if (joinedmatches.contains(listmap.get((int)n1).get("key").toString())) {
							if (listmap.get((int)n1).get("status").toString().equals("start")) {
								map = new HashMap<>();
								if (listmap.get((int)n1).containsKey("img")) {
									map.put("img", listmap.get((int)n1).get("img").toString());
								}
								if (listmap.get((int)n1).containsKey("category")) {
									map.put("category", listmap.get((int)n1).get("category").toString());
								}
								if (listmap.get((int)n1).containsKey("joinfee")) {
									map.put("joinfee", listmap.get((int)n1).get("joinfee").toString());
								}
								if (listmap.get((int)n1).containsKey("key")) {
									map.put("key", listmap.get((int)n1).get("key").toString());
								}
								if (listmap.get((int)n1).containsKey("laga")) {
									map.put("laga", listmap.get((int)n1).get("laga").toString());
								}
								if (listmap.get((int)n1).containsKey("left")) {
									map.put("left", listmap.get((int)n1).get("left").toString());
								}
								if (listmap.get((int)n1).containsKey("map")) {
									map.put("map", listmap.get((int)n1).get("map").toString());
								}
								if (listmap.get((int)n1).containsKey("name")) {
									map.put("name", listmap.get((int)n1).get("name").toString());
								}
								if (listmap.get((int)n1).containsKey("per kill")) {
									map.put("per kill", listmap.get((int)n1).get("per kill").toString());
								}
								if (listmap.get((int)n1).containsKey("room password")) {
									map.put("room password", listmap.get((int)n1).get("room password").toString());
								}
								if (listmap.get((int)n1).containsKey("room id")) {
									map.put("room id", listmap.get((int)n1).get("room id").toString());
								}
								if (listmap.get((int)n1).containsKey("status")) {
									map.put("status", listmap.get((int)n1).get("status").toString());
								}
								if (listmap.get((int)n1).containsKey("stream link")) {
									map.put("stream link", listmap.get((int)n1).get("stream link").toString());
								}
								if (listmap.get((int)n1).containsKey("time")) {
									map.put("time", listmap.get((int)n1).get("time").toString());
								}
								if (listmap.get((int)n1).containsKey("total")) {
									map.put("total", listmap.get((int)n1).get("total").toString());
								}
								if (listmap.get((int)n1).containsKey("total prize")) {
									map.put("total prize", listmap.get((int)n1).get("total prize").toString());
								}
								if (listmap.get((int)n1).containsKey("type")) {
									map.put("type", listmap.get((int)n1).get("type").toString());
								}
								if (listmap.get((int)n1).containsKey("version")) {
									map.put("version", listmap.get((int)n1).get("version").toString());
								}
								if (listmap.get((int)n1).containsKey("money1")) {
									map.put("money1", listmap.get((int)n1).get("money1").toString());
								}
								if (listmap.get((int)n1).containsKey("money2")) {
									map.put("money2", listmap.get((int)n1).get("money2").toString());
								}
								if (listmap.get((int)n1).containsKey("money3")) {
									map.put("money3", listmap.get((int)n1).get("money3").toString());
								}
								if (listmap.get((int)n1).containsKey("money4")) {
									map.put("money4", listmap.get((int)n1).get("money4").toString());
								}
								if (listmap.get((int)n1).containsKey("money5")) {
									map.put("money5", listmap.get((int)n1).get("money5").toString());
								}
								if (listmap.get((int)n1).containsKey("money6")) {
									map.put("money6", listmap.get((int)n1).get("money6").toString());
								}
								if (listmap.get((int)n1).containsKey("money7")) {
									map.put("money7", listmap.get((int)n1).get("money7").toString());
								}
								if (listmap.get((int)n1).containsKey("money8")) {
									map.put("money8", listmap.get((int)n1).get("money8").toString());
								}
								if (listmap.get((int)n1).containsKey("managed by")) {
									map.put("managed by", listmap.get((int)n1).get("managed by").toString());
								}
								listmap1.add(map);
								n1++;
							} else {
								n1++;
							}
						} else {
							n1++;
						}
					} else {
						n1++;
					}
				}
				listview1.setAdapter(new Listview1Adapter(listmap1));
				((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	
	public void _list2() {
		listmap3.clear();
		map2.clear();
		listmap2.clear();
		All.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap2 = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap2.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				n2 = 0;
				for(int _repeat327 = 0; _repeat327 < (int)(listmap2.size()); _repeat327++) {
					if (listmap2.get((int)n2).get("category").toString().equals(getIntent().getStringExtra("category"))) {
						if (joinedmatches.contains(listmap2.get((int)n2).get("key").toString())) {
							if (listmap2.get((int)n2).get("status").toString().equals("pending")) {
								map2 = new HashMap<>();
								map2.put("img", listmap2.get((int)n2).get("img").toString());
								map2.put("category", listmap2.get((int)n2).get("category").toString());
								map2.put("joinfee", listmap2.get((int)n2).get("joinfee").toString());
								map2.put("key", listmap2.get((int)n2).get("key").toString());
								map2.put("laga", listmap2.get((int)n2).get("laga").toString());
								map2.put("left", listmap2.get((int)n2).get("left").toString());
								map2.put("map", listmap2.get((int)n2).get("map").toString());
								map2.put("name", listmap2.get((int)n2).get("name").toString());
								map2.put("per kill", listmap2.get((int)n2).get("per kill").toString());
								map2.put("room password", listmap2.get((int)n2).get("room password").toString());
								map2.put("room id", listmap2.get((int)n2).get("room id").toString());
								map2.put("status", listmap2.get((int)n2).get("status").toString());
								map2.put("stream link", listmap2.get((int)n2).get("stream link").toString());
								map2.put("time", listmap2.get((int)n2).get("time").toString());
								map2.put("total", listmap2.get((int)n2).get("total").toString());
								map2.put("type", listmap2.get((int)n2).get("type").toString());
								map2.put("total prize", listmap2.get((int)n2).get("total prize").toString());
								map2.put("version", listmap2.get((int)n2).get("version").toString());
								map2.put("managed by", listmap2.get((int)n2).get("managed by").toString());
								if (listmap2.get((int)n2).containsKey("money1")) {
									map2.put("money1", listmap2.get((int)n2).get("money1").toString());
								}
								if (listmap2.get((int)n2).containsKey("money2")) {
									map2.put("money2", listmap2.get((int)n2).get("money2").toString());
								}
								if (listmap2.get((int)n2).containsKey("money3")) {
									map2.put("money3", listmap2.get((int)n2).get("money3").toString());
								}
								if (listmap2.get((int)n2).containsKey("money4")) {
									map2.put("money4", listmap2.get((int)n2).get("money4").toString());
								}
								if (listmap2.get((int)n2).containsKey("money5")) {
									map2.put("money5", listmap2.get((int)n2).get("money5").toString());
								}
								if (listmap2.get((int)n2).containsKey("money6")) {
									map2.put("money6", listmap2.get((int)n2).get("money6").toString());
								}
								if (listmap2.get((int)n2).containsKey("money7")) {
									map2.put("money7", listmap2.get((int)n2).get("money7").toString());
								}
								if (listmap2.get((int)n2).containsKey("money8")) {
									map2.put("money8", listmap2.get((int)n2).get("money8").toString());
								}
								listmap3.add(map2);
								n2++;
							} else {
								n2++;
							}
						} else {
							n2++;
						}
					} else {
						n2++;
					}
				}
				listview2.setAdapter(new Listview2Adapter(listmap3));
				((BaseAdapter)listview2.getAdapter()).notifyDataSetChanged();
				if (map2.isEmpty()) {
					linear_empty.setVisibility(View.VISIBLE);
					lay1.setVisibility(View.GONE);
					lay2.setVisibility(View.GONE);
					lay3.setVisibility(View.GONE);
					h_1.setText("No Upcoming Matches !");
					h_2.setText("There Are No Upcoming Matches Currently.\n Check Back In Some Time...");
				} else {
					linear_empty.setVisibility(View.GONE);
					lay1.setVisibility(View.GONE);
					lay2.setVisibility(View.VISIBLE);
					lay3.setVisibility(View.GONE);
				}
				_loadingdialog(false, "");
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	
	public void _list3() {
		map3.clear();
		listmap4.clear();
		listmap5.clear();
		All.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap4 = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap4.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				n3 = 0;
				for(int _repeat327 = 0; _repeat327 < (int)(listmap4.size()); _repeat327++) {
					if (listmap4.get((int)n3).containsKey("category") && listmap4.get((int)n3).containsKey("status")) {
						if (listmap4.get((int)n3).get("category").toString().equals(getIntent().getStringExtra("category"))) {
							if (joinedmatches.contains(listmap4.get((int)n3).get("key").toString())) {
								if (listmap4.get((int)n3).get("status").toString().equals("done")) {
									map3 = new HashMap<>();
									if (listmap4.get((int)n3).containsKey("img")) {
										map3.put("img", listmap4.get((int)n3).get("img").toString());
									}
									if (listmap4.get((int)n3).containsKey("category")) {
										map3.put("category", listmap4.get((int)n3).get("category").toString());
									}
									if (listmap4.get((int)n3).containsKey("joinfee")) {
										map3.put("joinfee", listmap4.get((int)n3).get("joinfee").toString());
									}
									if (listmap4.get((int)n3).containsKey("key")) {
										map3.put("key", listmap4.get((int)n3).get("key").toString());
									}
									if (listmap4.get((int)n3).containsKey("laga")) {
										map3.put("laga", listmap4.get((int)n3).get("laga").toString());
									}
									if (listmap4.get((int)n3).containsKey("left")) {
										map3.put("left", listmap4.get((int)n3).get("left").toString());
									}
									if (listmap4.get((int)n3).containsKey("map")) {
										map3.put("map", listmap4.get((int)n3).get("map").toString());
									}
									if (listmap4.get((int)n3).containsKey("name")) {
										map3.put("name", listmap4.get((int)n3).get("name").toString());
									}
									if (listmap4.get((int)n3).containsKey("per kill")) {
										map3.put("per kill", listmap4.get((int)n3).get("per kill").toString());
									}
									if (listmap4.get((int)n3).containsKey("room password")) {
										map3.put("room password", listmap4.get((int)n3).get("room password").toString());
									}
									if (listmap4.get((int)n3).containsKey("room id")) {
										map3.put("room id", listmap4.get((int)n3).get("room id").toString());
									}
									if (listmap4.get((int)n3).containsKey("status")) {
										map3.put("status", listmap4.get((int)n3).get("status").toString());
									}
									if (listmap4.get((int)n3).containsKey("stream link")) {
										map3.put("stream link", listmap4.get((int)n3).get("stream link").toString());
									}
									if (listmap4.get((int)n3).containsKey("time")) {
										map3.put("time", listmap4.get((int)n3).get("time").toString());
									}
									if (listmap4.get((int)n3).containsKey("total")) {
										map3.put("total", listmap4.get((int)n3).get("total").toString());
									}
									if (listmap4.get((int)n3).containsKey("total prize")) {
										map3.put("total prize", listmap4.get((int)n3).get("total prize").toString());
									}
									if (listmap4.get((int)n3).containsKey("type")) {
										map3.put("type", listmap4.get((int)n3).get("type").toString());
									}
									if (listmap4.get((int)n3).containsKey("version")) {
										map3.put("version", listmap4.get((int)n3).get("version").toString());
									}
									if (listmap4.get((int)n3).containsKey("money1")) {
										map3.put("money1", listmap4.get((int)n3).get("money1").toString());
									}
									if (listmap4.get((int)n3).containsKey("money2")) {
										map3.put("money2", listmap4.get((int)n3).get("money2").toString());
									}
									if (listmap4.get((int)n3).containsKey("money3")) {
										map3.put("money3", listmap4.get((int)n3).get("money3").toString());
									}
									if (listmap4.get((int)n3).containsKey("money4")) {
										map3.put("money4", listmap4.get((int)n3).get("money4").toString());
									}
									if (listmap4.get((int)n3).containsKey("money5")) {
										map3.put("money5", listmap4.get((int)n3).get("money5").toString());
									}
									if (listmap4.get((int)n3).containsKey("money6")) {
										map3.put("money6", listmap4.get((int)n3).get("money6").toString());
									}
									if (listmap4.get((int)n3).containsKey("money7")) {
										map3.put("money7", listmap4.get((int)n3).get("money7").toString());
									}
									if (listmap4.get((int)n3).containsKey("money8")) {
										map3.put("money8", listmap4.get((int)n3).get("money8").toString());
									}
									if (listmap.get((int)n3).containsKey("managed by")) {
										map3.put("managed by", listmap4.get((int)n3).get("managed by").toString());
									}
									listmap5.add(map3);
									n3++;
								} else {
									n3++;
								}
							} else {
								n3++;
							}
						} else {
							n3++;
						}
					} else {
						n3++;
					}
				}
				listview3.setAdapter(new Listview3Adapter(listmap5));
				((BaseAdapter)listview3.getAdapter()).notifyDataSetChanged();
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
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
	
	
	public void _addCardView(final View _layoutView, final double _margins, final double _cornerRadius, final double _cardElevation, final double _cardMaxElevation, final boolean _preventCornerOverlap, final String _backgroundColor) {
		androidx.cardview.widget.CardView cv = new androidx.cardview.widget.CardView(this);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
		int m = (int)_margins;
		lp.setMargins(m,m,m,m);
		cv.setLayoutParams(lp);
		int c = Color.parseColor(_backgroundColor);
		cv.setCardBackgroundColor(c);
		cv.setRadius((float)_cornerRadius);
		cv.setCardElevation((float)_cardElevation);
		cv.setMaxCardElevation((float)_cardMaxElevation);
		cv.setPreventCornerOverlap(_preventCornerOverlap);
		if(_layoutView.getParent() instanceof LinearLayout){
			ViewGroup vg = ((ViewGroup)_layoutView.getParent());
			vg.removeView(_layoutView);
			vg.addView(cv);
			cv.addView(_layoutView);
		}{
		}
	}
	
	
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#f44336"), Color.parseColor("#f44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _data() {
		
	}
	
	
	public void _mymatch() {
		listmap.clear();
		User.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				n = 0;
				for(int _repeat15 = 0; _repeat15 < (int)(listmap.size()); _repeat15++) {
					if (listmap.get((int)n).get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
						if (!joinedmatches.contains(listmap.get((int)n).get("match key").toString())) {
							joinedmatches.add(listmap.get((int)n).get("match key").toString());
							n++;
						} else {
							n++;
						}
					} else {
						n++;
					}
				}
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.tournament_3, null);
			}
			
			final androidx.cardview.widget.CardView CardView1 = _view.findViewById(R.id.CardView1);
			final LinearLayout room_background = _view.findViewById(R.id.room_background);
			final LinearLayout LinearLayout1 = _view.findViewById(R.id.LinearLayout1);
			final ImageView ImageView1 = _view.findViewById(R.id.ImageView1);
			final LinearLayout background = _view.findViewById(R.id.background);
			final Button button2 = _view.findViewById(R.id.button2);
			final LinearLayout linear34 = _view.findViewById(R.id.linear34);
			final LinearLayout price_list = _view.findViewById(R.id.price_list);
			final LinearLayout mapping_list = _view.findViewById(R.id.mapping_list);
			final ImageView imageview4 = _view.findViewById(R.id.imageview4);
			final LinearLayout linear35 = _view.findViewById(R.id.linear35);
			final TextView n = _view.findViewById(R.id.n);
			final TextView time = _view.findViewById(R.id.time);
			final LinearLayout linear37 = _view.findViewById(R.id.linear37);
			final LinearLayout linear38 = _view.findViewById(R.id.linear38);
			final LinearLayout linear39 = _view.findViewById(R.id.linear39);
			final LinearLayout LinearLayout241 = _view.findViewById(R.id.LinearLayout241);
			final LinearLayout LinearLayout238 = _view.findViewById(R.id.LinearLayout238);
			final TextView textview42 = _view.findViewById(R.id.textview42);
			final ImageView ImageView9 = _view.findViewById(R.id.ImageView9);
			final ImageView ImageView5 = _view.findViewById(R.id.ImageView5);
			final TextView PRIZE = _view.findViewById(R.id.PRIZE);
			final LinearLayout LinearLayout242 = _view.findViewById(R.id.LinearLayout242);
			final LinearLayout LinearLayout239 = _view.findViewById(R.id.LinearLayout239);
			final TextView textview44 = _view.findViewById(R.id.textview44);
			final ImageView ImageView6 = _view.findViewById(R.id.ImageView6);
			final TextView KILL = _view.findViewById(R.id.KILL);
			final LinearLayout LinearLayout243 = _view.findViewById(R.id.LinearLayout243);
			final LinearLayout LinearLayout240 = _view.findViewById(R.id.LinearLayout240);
			final TextView textview46 = _view.findViewById(R.id.textview46);
			final ImageView ImageView7 = _view.findViewById(R.id.ImageView7);
			final TextView ENTRY = _view.findViewById(R.id.ENTRY);
			final LinearLayout linear234 = _view.findViewById(R.id.linear234);
			final LinearLayout linear235 = _view.findViewById(R.id.linear235);
			final LinearLayout linear236 = _view.findViewById(R.id.linear236);
			final TextView textview48 = _view.findViewById(R.id.textview48);
			final TextView TYPE = _view.findViewById(R.id.TYPE);
			final TextView textview50 = _view.findViewById(R.id.textview50);
			final TextView VERSION = _view.findViewById(R.id.VERSION);
			final TextView textview52 = _view.findViewById(R.id.textview52);
			final TextView map = _view.findViewById(R.id.map);
			
			CardView1.setRadius((float)10);
			button2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)8, (int)2, 0xFF00BCD4, 0xFFFFFFFF));
			if (_data.get((int)_position).containsKey("img")) {
				if (_data.get((int)_position).get("img").toString().equals("")) {
					
				} else {
					ImageView1.setVisibility(View.VISIBLE);
					Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("img").toString())).into(ImageView1);
				}
			}
			if (_data.get((int)_position).containsKey("name")) {
				n.setText(_data.get((int)_position).get("name").toString());
			}
			if (_data.get((int)_position).containsKey("time")) {
				time.setText("Time : ".concat(_data.get((int)_position).get("time").toString()));
			}
			if (_data.get((int)_position).containsKey("total prize")) {
				PRIZE.setText(_data.get((int)_position).get("total prize").toString());
			}
			if (_data.get((int)_position).containsKey("per kill")) {
				KILL.setText(_data.get((int)_position).get("per kill").toString());
			}
			if (_data.get((int)_position).get("joinfee").toString().equals("0")) {
				ENTRY.setText("Free");
				ENTRY.setTextColor(0xFF008000);
			} else {
				ENTRY.setText(_data.get((int)_position).get("joinfee").toString());
				ENTRY.setTextColor(0xFF000000);
			}
			if (_data.get((int)_position).containsKey("type")) {
				TYPE.setText(_data.get((int)_position).get("type").toString());
			}
			if (_data.get((int)_position).containsKey("version")) {
				VERSION.setText(_data.get((int)_position).get("version").toString());
			}
			if (_data.get((int)_position).containsKey("map")) {
				map.setText(_data.get((int)_position).get("map").toString());
			}
			ImageView9.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			LinearLayout241.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			if (_data.get((int)_position).containsKey("room id") && (_data.get((int)_position).containsKey("room password") && _data.get((int)_position).containsKey("key"))) {
				if (liststring.contains(_data.get((int)_position).get("key").toString())) {
					room_background.setVisibility(View.VISIBLE);
				} else {
					if (!liststring.contains(_data.get((int)_position).get("key").toString())) {
						room_background.setVisibility(View.GONE);
					}
				}
			}
			CardView1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if (_data.get((int)_position).containsKey("key")) {
						i.setClass(getApplicationContext(), DetailActivity.class);
						i.putExtra("key", _data.get((int)_position).get("key").toString());
						i.putExtra("batao", "start");
						if (room_background.getVisibility() == View.VISIBLE) {
							i.putExtra("join", "yes");
						} else {
							i.putExtra("join", "no");
						}
						i.putExtra("time", _data.get((int)_position).get("time").toString());
						i.putExtra("room id", _data.get((int)_position).get("room id").toString());
						i.putExtra("room password", _data.get((int)_position).get("room password").toString());
						i.putExtra("joinfee", _data.get((int)_position).get("joinfee").toString());
						i.putExtra("category", _data.get((int)_position).get("category").toString());
						i.putExtra("money1", _data.get((int)_position).get("money1").toString());
						i.putExtra("money2", _data.get((int)_position).get("money2").toString());
						startActivity(i);
					}
				}
			});
			
			return _view;
		}
	}
	
	public class Listview2Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview2Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.tournament_1, null);
			}
			
			final androidx.cardview.widget.CardView CardView1 = _view.findViewById(R.id.CardView1);
			final LinearLayout room_background = _view.findViewById(R.id.room_background);
			final LinearLayout LinearLayout1 = _view.findViewById(R.id.LinearLayout1);
			final ImageView ImageView1 = _view.findViewById(R.id.ImageView1);
			final LinearLayout background = _view.findViewById(R.id.background);
			final LinearLayout linear223 = _view.findViewById(R.id.linear223);
			final LinearLayout linear34 = _view.findViewById(R.id.linear34);
			final LinearLayout price_list = _view.findViewById(R.id.price_list);
			final LinearLayout mapping_list = _view.findViewById(R.id.mapping_list);
			final ImageView imageview4 = _view.findViewById(R.id.imageview4);
			final LinearLayout linear35 = _view.findViewById(R.id.linear35);
			final TextView n = _view.findViewById(R.id.n);
			final TextView time = _view.findViewById(R.id.time);
			final LinearLayout linear37 = _view.findViewById(R.id.linear37);
			final LinearLayout linear38 = _view.findViewById(R.id.linear38);
			final LinearLayout linear39 = _view.findViewById(R.id.linear39);
			final LinearLayout LinearLayout241 = _view.findViewById(R.id.LinearLayout241);
			final LinearLayout LinearLayout238 = _view.findViewById(R.id.LinearLayout238);
			final TextView textview42 = _view.findViewById(R.id.textview42);
			final ImageView ImageView9 = _view.findViewById(R.id.ImageView9);
			final ImageView ImageView5 = _view.findViewById(R.id.ImageView5);
			final TextView PRIZE = _view.findViewById(R.id.PRIZE);
			final LinearLayout LinearLayout242 = _view.findViewById(R.id.LinearLayout242);
			final LinearLayout LinearLayout239 = _view.findViewById(R.id.LinearLayout239);
			final TextView textview44 = _view.findViewById(R.id.textview44);
			final ImageView ImageView6 = _view.findViewById(R.id.ImageView6);
			final TextView KILL = _view.findViewById(R.id.KILL);
			final LinearLayout LinearLayout243 = _view.findViewById(R.id.LinearLayout243);
			final LinearLayout LinearLayout240 = _view.findViewById(R.id.LinearLayout240);
			final TextView textview46 = _view.findViewById(R.id.textview46);
			final ImageView ImageView7 = _view.findViewById(R.id.ImageView7);
			final TextView ENTRY = _view.findViewById(R.id.ENTRY);
			final LinearLayout linear234 = _view.findViewById(R.id.linear234);
			final LinearLayout linear235 = _view.findViewById(R.id.linear235);
			final LinearLayout linear236 = _view.findViewById(R.id.linear236);
			final TextView textview48 = _view.findViewById(R.id.textview48);
			final TextView TYPE = _view.findViewById(R.id.TYPE);
			final TextView textview50 = _view.findViewById(R.id.textview50);
			final TextView VERSION = _view.findViewById(R.id.VERSION);
			final TextView textview52 = _view.findViewById(R.id.textview52);
			final TextView map = _view.findViewById(R.id.map);
			final LinearLayout linear224 = _view.findViewById(R.id.linear224);
			final Button button1 = _view.findViewById(R.id.button1);
			final ProgressBar progressbar1 = _view.findViewById(R.id.progressbar1);
			final LinearLayout linear226 = _view.findViewById(R.id.linear226);
			final TextView spot = _view.findViewById(R.id.spot);
			final LinearLayout linear227 = _view.findViewById(R.id.linear227);
			final TextView laga = _view.findViewById(R.id.laga);
			final TextView total = _view.findViewById(R.id.total);
			
			button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF3D9CC1, 0xFFFFFFFF));
			CardView1.setRadius((float)8);
			if (_data.get((int)_position).containsKey("img")) {
				if (_data.get((int)_position).get("img").toString().equals("")) {
					
				} else {
					ImageView1.setVisibility(View.VISIBLE);
					Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("img").toString())).into(ImageView1);
				}
			}
			if (_data.get((int)_position).containsKey("name")) {
				n.setText(_data.get((int)_position).get("name").toString());
			}
			if (_data.get((int)_position).containsKey("time")) {
				time.setText("Time : ".concat(_data.get((int)_position).get("time").toString()));
			}
			if (_data.get((int)_position).containsKey("total prize")) {
				PRIZE.setText(_data.get((int)_position).get("total prize").toString());
			}
			if (_data.get((int)_position).containsKey("per kill")) {
				KILL.setText(_data.get((int)_position).get("per kill").toString());
			}
			if (_data.get((int)_position).get("joinfee").toString().equals("0")) {
				ENTRY.setText("Free");
				ENTRY.setTextColor(0xFF008000);
			} else {
				ENTRY.setText(_data.get((int)_position).get("joinfee").toString());
				ENTRY.setTextColor(0xFF000000);
			}
			if (_data.get((int)_position).containsKey("type")) {
				TYPE.setText(_data.get((int)_position).get("type").toString());
			}
			if (_data.get((int)_position).containsKey("version")) {
				VERSION.setText(_data.get((int)_position).get("version").toString());
			}
			if (_data.get((int)_position).containsKey("map")) {
				map.setText(_data.get((int)_position).get("map").toString());
			}
			if (_data.get((int)_position).containsKey("left")) {
				spot.setText("Only ".concat(_data.get((int)_position).get("left").toString().concat(" spots left")));
			}
			if (_data.get((int)_position).containsKey("laga")) {
				laga.setText(_data.get((int)_position).get("laga").toString());
			}
			if (_data.get((int)_position).containsKey("total")) {
				total.setText("/".concat(_data.get((int)_position).get("total").toString()));
			}
			progressbar1.setProgress((int)Double.parseDouble(String.valueOf((long)((100 * Double.parseDouble(_data.get((int)_position).get("laga").toString())) / Double.parseDouble(_data.get((int)_position).get("total").toString())))));
			if (_data.get((int)_position).containsKey("room id") && (_data.get((int)_position).containsKey("room password") && _data.get((int)_position).containsKey("key"))) {
				if (liststring.contains(_data.get((int)_position).get("key").toString())) {
					button1.setText("JOINED");
					room_background.setVisibility(View.VISIBLE);
					button1.setOnClickListener(new View.OnClickListener() {
						@Override
						public void onClick(View _view) {
							button1.setEnabled(false);
						}
					});
				} else {
					if (!liststring.contains(_data.get((int)_position).get("key").toString())) {
						button1.setEnabled(true);
						room_background.setVisibility(View.GONE);
						button1.setText("JOIN");
					}
				}
			}
			CardView1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if (_data.get((int)_position).containsKey("key")) {
						i.setClass(getApplicationContext(), DetailActivity.class);
						i.putExtra("key", _data.get((int)_position).get("key").toString());
						i.putExtra("batao", "pending");
						if (room_background.getVisibility() == View.VISIBLE) {
							i.putExtra("mop", "joint successful");
							i.putExtra("room id", _data.get((int)_position).get("room id").toString());
							i.putExtra("room password", _data.get((int)_position).get("room password").toString());
							i.putExtra("time", _data.get((int)_position).get("time").toString());
							i.putExtra("join", "yes");
						} else {
							i.putExtra("mop", "You haven't yet joined this match. Go ahead and join now!");
							i.putExtra("joinfee", _data.get((int)_position).get("joinfee").toString());
							i.putExtra("join", "no");
						}
						i.putExtra("category", _data.get((int)_position).get("category").toString());
						i.putExtra("money2", _data.get((int)_position).get("money2").toString());
						startActivity(i);
					}
				}
			});
			button1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if (_data.get((int)_position).containsKey("category") && (_data.get((int)_position).containsKey("joinfee") && _data.get((int)_position).containsKey("key"))) {
						i.setClass(getApplicationContext(), JoinActivity.class);
						i.putExtra("joinfee", _data.get((int)_position).get("joinfee").toString());
						i.putExtra("category", _data.get((int)_position).get("category").toString());
						i.putExtra("type", _data.get((int)_position).get("type").toString());
						i.putExtra("key", _data.get((int)_position).get("key").toString());
						startActivity(i);
					}
				}
			});
			if (_data.get((int)_position).containsKey("left")) {
				if (_data.get((int)_position).get("left").toString().equals("0")) {
					spot.setText("No Spots Left! Match is Full.");
					button1.setText("Match Full");
					button1.setEnabled(false);
					spot.setTextColor(0xFFF44336);
				} else {
					if (!_data.get((int)_position).get("left").toString().equals("0")) {
						button1.setEnabled(true);
					}
				}
			}
			ImageView9.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			LinearLayout241.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			if (button1.getText().toString().equals("JOINED")) {
				button1.setEnabled(false);
			} else {
				
			}
			
			return _view;
		}
	}
	
	public class Listview3Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview3Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.tournament_2, null);
			}
			
			final androidx.cardview.widget.CardView CardView1 = _view.findViewById(R.id.CardView1);
			final LinearLayout room_background = _view.findViewById(R.id.room_background);
			final LinearLayout LinearLayout1 = _view.findViewById(R.id.LinearLayout1);
			final ImageView ImageView1 = _view.findViewById(R.id.ImageView1);
			final LinearLayout background = _view.findViewById(R.id.background);
			final LinearLayout WATCH_button = _view.findViewById(R.id.WATCH_button);
			final LinearLayout linear34 = _view.findViewById(R.id.linear34);
			final LinearLayout price_list = _view.findViewById(R.id.price_list);
			final LinearLayout mapping_list = _view.findViewById(R.id.mapping_list);
			final ImageView imageview4 = _view.findViewById(R.id.imageview4);
			final LinearLayout linear35 = _view.findViewById(R.id.linear35);
			final TextView n = _view.findViewById(R.id.n);
			final TextView time = _view.findViewById(R.id.time);
			final LinearLayout linear37 = _view.findViewById(R.id.linear37);
			final LinearLayout linear38 = _view.findViewById(R.id.linear38);
			final LinearLayout linear39 = _view.findViewById(R.id.linear39);
			final LinearLayout LinearLayout241 = _view.findViewById(R.id.LinearLayout241);
			final LinearLayout LinearLayout238 = _view.findViewById(R.id.LinearLayout238);
			final TextView textview42 = _view.findViewById(R.id.textview42);
			final ImageView ImageView9 = _view.findViewById(R.id.ImageView9);
			final ImageView ImageView5 = _view.findViewById(R.id.ImageView5);
			final TextView PRIZE = _view.findViewById(R.id.PRIZE);
			final LinearLayout LinearLayout242 = _view.findViewById(R.id.LinearLayout242);
			final LinearLayout LinearLayout239 = _view.findViewById(R.id.LinearLayout239);
			final TextView textview44 = _view.findViewById(R.id.textview44);
			final ImageView ImageView6 = _view.findViewById(R.id.ImageView6);
			final TextView KILL = _view.findViewById(R.id.KILL);
			final LinearLayout LinearLayout243 = _view.findViewById(R.id.LinearLayout243);
			final LinearLayout LinearLayout240 = _view.findViewById(R.id.LinearLayout240);
			final TextView textview46 = _view.findViewById(R.id.textview46);
			final ImageView ImageView7 = _view.findViewById(R.id.ImageView7);
			final TextView ENTRY = _view.findViewById(R.id.ENTRY);
			final LinearLayout linear234 = _view.findViewById(R.id.linear234);
			final LinearLayout linear235 = _view.findViewById(R.id.linear235);
			final LinearLayout linear236 = _view.findViewById(R.id.linear236);
			final TextView textview48 = _view.findViewById(R.id.textview48);
			final TextView TYPE = _view.findViewById(R.id.TYPE);
			final TextView textview50 = _view.findViewById(R.id.textview50);
			final TextView VERSION = _view.findViewById(R.id.VERSION);
			final TextView textview52 = _view.findViewById(R.id.textview52);
			final TextView map = _view.findViewById(R.id.map);
			final Button WATCH = _view.findViewById(R.id.WATCH);
			final Button button4 = _view.findViewById(R.id.button4);
			
			CardView1.setRadius((float)10);
			button4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)8, (int)2, 0xFFE53935, 0xFFFFFFFF));
			if (_data.get((int)_position).containsKey("img")) {
				if (_data.get((int)_position).get("img").toString().equals("")) {
					
				} else {
					ImageView1.setVisibility(View.VISIBLE);
					Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("img").toString())).into(ImageView1);
				}
			}
			if (_data.get((int)_position).containsKey("name")) {
				n.setText(_data.get((int)_position).get("name").toString());
			}
			if (_data.get((int)_position).containsKey("time")) {
				time.setText("Time : ".concat(_data.get((int)_position).get("time").toString()));
			}
			if (_data.get((int)_position).containsKey("total prize")) {
				PRIZE.setText(_data.get((int)_position).get("total prize").toString());
			}
			if (_data.get((int)_position).containsKey("per kill")) {
				KILL.setText(_data.get((int)_position).get("per kill").toString());
			}
			if (_data.get((int)_position).get("joinfee").toString().equals("0")) {
				ENTRY.setText("Free");
				ENTRY.setTextColor(0xFF008000);
			} else {
				ENTRY.setText(_data.get((int)_position).get("joinfee").toString());
				ENTRY.setTextColor(0xFF000000);
			}
			if (_data.get((int)_position).containsKey("type")) {
				TYPE.setText(_data.get((int)_position).get("type").toString());
			}
			if (_data.get((int)_position).containsKey("version")) {
				VERSION.setText(_data.get((int)_position).get("version").toString());
			}
			if (_data.get((int)_position).containsKey("map")) {
				map.setText(_data.get((int)_position).get("map").toString());
			}
			ImageView9.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			LinearLayout241.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(MymatchActivity.this);
					
					View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
					TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
					textview20.setText(_data.get((int)_position).get("money1").toString());
					TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
					p.setText(_data.get((int)_position).get("money2").toString());
					LinearLayout bg = (LinearLayout) bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = (LinearLayout) bottomSheetView.findViewById(R.id.po);
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,   // top left
						30,30,   // top right
						0,0,     // bottom right
						0,0      // bottom left
					});
					
					top_container.setBackground(gd1);
					LinearLayout LinearLayout1 = (LinearLayout) bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
							bottomSheetDialog.dismiss();
						}
					});
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				}
			});
			if (_data.get((int)_position).containsKey("room id") && (_data.get((int)_position).containsKey("room password") && _data.get((int)_position).containsKey("key"))) {
				if (liststring.contains(_data.get((int)_position).get("key").toString())) {
					room_background.setVisibility(View.VISIBLE);
				} else {
					if (!liststring.contains(_data.get((int)_position).get("key").toString())) {
						room_background.setVisibility(View.GONE);
					}
				}
			}
			CardView1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if (_data.get((int)_position).containsKey("key")) {
						i.setClass(getApplicationContext(), DetailActivity.class);
						i.putExtra("key", _data.get((int)_position).get("key").toString());
						i.putExtra("batao", "done");
						if (room_background.getVisibility() == View.VISIBLE) {
							i.putExtra("join", "yes");
						} else {
							i.putExtra("join", "no");
						}
						i.putExtra("time", _data.get((int)_position).get("time").toString());
						i.putExtra("room id", _data.get((int)_position).get("room id").toString());
						i.putExtra("room password", _data.get((int)_position).get("room password").toString());
						i.putExtra("joinfee", _data.get((int)_position).get("joinfee").toString());
						i.putExtra("name", _data.get((int)_position).get("name").toString());
						i.putExtra("total prize", _data.get((int)_position).get("total prize").toString());
						i.putExtra("per kill", _data.get((int)_position).get("per kill").toString());
						i.putExtra("type", _data.get((int)_position).get("type").toString());
						i.putExtra("category", _data.get((int)_position).get("category").toString());
						i.putExtra("money2", _data.get((int)_position).get("money2").toString());
						startActivity(i);
					}
				}
			});
			
			return _view;
		}
	}
}
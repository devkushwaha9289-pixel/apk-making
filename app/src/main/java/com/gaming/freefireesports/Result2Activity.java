package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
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
import java.util.regex.*;
import org.json.*;
import androidx.core.widget.NestedScrollView;

public class Result2Activity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private double n = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private HashMap<String, Object> map2 = new HashMap<>();
	private HashMap<String, Object> map3 = new HashMap<>();
	private double n1 = 0;
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> winlist = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> winners = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> runnerup = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap6 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> result_listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> result_listmapy = new ArrayList<>();
	
	private LinearLayout LinearLayout1;
	private LinearLayout LinearLayout2;
	private LinearLayout linear1;
	private LinearLayout LinearLayout13;
	private ListView listview1;
	private TextView TextView1;
	private TextView TextView2;
	private LinearLayout LinearLayout26;
	private ListView ListView5;
	private ListView ListView4;
	private LinearLayout linear19;
	private LinearLayout linear18;
	private LinearLayout linear17;
	private LinearLayout linear14;
	private LinearLayout linear15;
	private TextView textview11;
	private ImageView imageview6;
	private ImageView imageview7;
	private TextView price;
	private LinearLayout linear12;
	private LinearLayout linear13;
	private TextView textview9;
	private ImageView imageview5;
	private TextView kill;
	private LinearLayout linear16;
	private LinearLayout linear20;
	private TextView textview13;
	private ImageView imageview8;
	private TextView entry;
	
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
	private DatabaseReference all = _firebase.getReference("user");
	private ChildEventListener _all_child_listener;
	private DatabaseReference match = _firebase.getReference("match");
	private ChildEventListener _match_child_listener;
	private DatabaseReference All = _firebase.getReference("Matches");
	private ChildEventListener _All_child_listener;
	private DatabaseReference Updates = _firebase.getReference("Updates");
	private ChildEventListener _Updates_child_listener;
	private DatabaseReference Rachel = _firebase.getReference("Rachel");
	private ChildEventListener _Rachel_child_listener;
	private DatabaseReference WINNER = _firebase.getReference("WINNER");
	private ChildEventListener _WINNER_child_listener;
	private DatabaseReference special = _firebase.getReference("special");
	private ChildEventListener _special_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.result2);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		LinearLayout1 = findViewById(R.id.LinearLayout1);
		LinearLayout2 = findViewById(R.id.LinearLayout2);
		linear1 = findViewById(R.id.linear1);
		LinearLayout13 = findViewById(R.id.LinearLayout13);
		listview1 = findViewById(R.id.listview1);
		TextView1 = findViewById(R.id.TextView1);
		TextView2 = findViewById(R.id.TextView2);
		LinearLayout26 = findViewById(R.id.LinearLayout26);
		ListView5 = findViewById(R.id.ListView5);
		ListView4 = findViewById(R.id.ListView4);
		linear19 = findViewById(R.id.linear19);
		linear18 = findViewById(R.id.linear18);
		linear17 = findViewById(R.id.linear17);
		linear14 = findViewById(R.id.linear14);
		linear15 = findViewById(R.id.linear15);
		textview11 = findViewById(R.id.textview11);
		imageview6 = findViewById(R.id.imageview6);
		imageview7 = findViewById(R.id.imageview7);
		price = findViewById(R.id.price);
		linear12 = findViewById(R.id.linear12);
		linear13 = findViewById(R.id.linear13);
		textview9 = findViewById(R.id.textview9);
		imageview5 = findViewById(R.id.imageview5);
		kill = findViewById(R.id.kill);
		linear16 = findViewById(R.id.linear16);
		linear20 = findViewById(R.id.linear20);
		textview13 = findViewById(R.id.textview13);
		imageview8 = findViewById(R.id.imageview8);
		entry = findViewById(R.id.entry);
		fauth = FirebaseAuth.getInstance();
		
		imageview6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = new com.google.android.material.bottomsheet.BottomSheetDialog(Result2Activity.this);
				
				View bottomSheetView; bottomSheetView = getLayoutInflater().inflate(R.layout.custom,null );
				bottomSheetDialog.setContentView(bottomSheetView);
				
				bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
				TextView textview20 = (TextView) bottomSheetView.findViewById(R.id.textview20);
				textview20.setText(getIntent().getStringExtra("money1"));
				TextView p = (TextView) bottomSheetView.findViewById(R.id.p);
				p.setText(getIntent().getStringExtra("money2"));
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
		
		_all_child_listener = new ChildEventListener() {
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
		all.addChildEventListener(_all_child_listener);
		
		_match_child_listener = new ChildEventListener() {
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
		match.addChildEventListener(_match_child_listener);
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("key")) {
					if (_childValue.get("key").toString().equals(getIntent().getStringExtra("key"))) {
						if (_childValue.containsKey("name")) {
							TextView1.setText(_childValue.get("name").toString().concat(" | ".concat(_childValue.get("type").toString())));
						}
						if (_childValue.containsKey("time")) {
							TextView2.setText("Organizing On ".concat(_childValue.get("time").toString()));
						}
						if (_childValue.containsKey("total prize")) {
							price.setText(_childValue.get("total prize").toString());
						}
						if (_childValue.containsKey("per kill")) {
							kill.setText(_childValue.get("per kill").toString());
						}
						if (_childValue.containsKey("joinfee")) {
							entry.setText(_childValue.get("joinfee").toString());
						}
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
		All.addChildEventListener(_All_child_listener);
		
		_Updates_child_listener = new ChildEventListener() {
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
		Updates.addChildEventListener(_Updates_child_listener);
		
		_Rachel_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				result_listmap.clear();
				Rachel.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						result_listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								result_listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						listview1.setAdapter(new Listview1Adapter(result_listmap));
						((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				result_listmap.clear();
				Rachel.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						result_listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								result_listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						listview1.setAdapter(new Listview1Adapter(result_listmap));
						((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		Rachel.addChildEventListener(_Rachel_child_listener);
		
		_WINNER_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				listmap2.clear();
				WINNER.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						result_listmapy = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								result_listmapy.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						ListView4.setAdapter(new ListView4Adapter(result_listmapy));
						((BaseAdapter)ListView4.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				listmap2.clear();
				WINNER.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						result_listmapy = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								result_listmapy.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						ListView4.setAdapter(new ListView4Adapter(result_listmapy));
						((BaseAdapter)ListView4.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		WINNER.addChildEventListener(_WINNER_child_listener);
		
		_special_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				special.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						listmap6 = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								listmap6.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						ListView5.setAdapter(new ListView5Adapter(listmap6));
						((BaseAdapter)ListView5.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				special.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						listmap6 = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								listmap6.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						ListView5.setAdapter(new ListView5Adapter(listmap6));
						((BaseAdapter)ListView5.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		special.addChildEventListener(_special_child_listener);
		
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
		TextView1.setText(getIntent().getStringExtra("name").concat(" | ".concat(getIntent().getStringExtra("type"))));
		TextView2.setText("Organizing On ".concat(getIntent().getStringExtra("time")));
		price.setText(getIntent().getStringExtra("total prize"));
		kill.setText(getIntent().getStringExtra("per kill"));
		entry.setText(getIntent().getStringExtra("joinfee"));
		_data();
		LinearLayout2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)8, 0xFFFFFFFF));
		LinearLayout26.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)8, 0xFFFFFFFF));
	}
	
	public void _data() {
		
	}
	
	
	public void _ppol() {
		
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
				_view = _inflater.inflate(R.layout.all_result3, null);
			}
			
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final LinearLayout option_linear = _view.findViewById(R.id.option_linear);
			final LinearLayout linear6 = _view.findViewById(R.id.linear6);
			final LinearLayout linear7 = _view.findViewById(R.id.linear7);
			final TextView textview6 = _view.findViewById(R.id.textview6);
			final TextView textview7 = _view.findViewById(R.id.textview7);
			final TextView textview8 = _view.findViewById(R.id.textview8);
			final TextView textview9 = _view.findViewById(R.id.textview9);
			final TextView textview10 = _view.findViewById(R.id.textview10);
			final TextView rank = _view.findViewById(R.id.rank);
			final TextView gamename = _view.findViewById(R.id.gamename);
			final TextView kill = _view.findViewById(R.id.kill);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final TextView amtwon = _view.findViewById(R.id.amtwon);
			
			if (_position == 0) {
				linear5.setVisibility(View.VISIBLE);
				textview6.setText("Full Result");
			} else {
				linear5.setVisibility(View.GONE);
			}
			if (result_listmap.get((int)_position).get("match key").toString().equals(getIntent().getStringExtra("key"))) {
				gamename.setText(result_listmap.get((int)_position).get("game name").toString());
				kill.setText(result_listmap.get((int)_position).get("kills").toString());
				amtwon.setText(result_listmap.get((int)_position).get("amount").toString());
				rank.setText(result_listmap.get((int)_position).get("winrank").toString());
				if (!gamename.getText().toString().equals("Player name")) {
					option_linear.setVisibility(View.VISIBLE);
					gamename.setText(gamename.getText().toString());
				} else {
					if (gamename.getText().toString().equals("Player name")) {
						option_linear.setVisibility(View.GONE);
					}
				}
			} else {
				option_linear.setVisibility(View.GONE);
			}
			
			return _view;
		}
	}
	
	public class ListView5Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public ListView5Adapter(ArrayList<HashMap<String, Object>> _arr) {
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
				_view = _inflater.inflate(R.layout.ppllk, null);
			}
			
			final LinearLayout bg1 = _view.findViewById(R.id.bg1);
			final TextView Title = _view.findViewById(R.id.Title);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView textview3 = _view.findViewById(R.id.textview3);
			
			if (getIntent().getStringExtra("key").equals(listmap6.get((int)_position).get("match key").toString())) {
				bg1.setVisibility(View.VISIBLE);
			} else {
				bg1.setVisibility(View.GONE);
			}
			textview3.setText(listmap6.get((int)_position).get("Terms").toString());
			
			return _view;
		}
	}
	
	public class ListView4Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public ListView4Adapter(ArrayList<HashMap<String, Object>> _arr) {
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
				_view = _inflater.inflate(R.layout.all_result3, null);
			}
			
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final LinearLayout option_linear = _view.findViewById(R.id.option_linear);
			final LinearLayout linear6 = _view.findViewById(R.id.linear6);
			final LinearLayout linear7 = _view.findViewById(R.id.linear7);
			final TextView textview6 = _view.findViewById(R.id.textview6);
			final TextView textview7 = _view.findViewById(R.id.textview7);
			final TextView textview8 = _view.findViewById(R.id.textview8);
			final TextView textview9 = _view.findViewById(R.id.textview9);
			final TextView textview10 = _view.findViewById(R.id.textview10);
			final TextView rank = _view.findViewById(R.id.rank);
			final TextView gamename = _view.findViewById(R.id.gamename);
			final TextView kill = _view.findViewById(R.id.kill);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final TextView amtwon = _view.findViewById(R.id.amtwon);
			
			if (_position == 0) {
				linear5.setVisibility(View.VISIBLE);
				textview6.setText("WINNER CHICKEN DINNER");
				textview7.setText("POS");
			} else {
				linear5.setVisibility(View.GONE);
			}
			if (getIntent().getStringExtra("key").equals(result_listmapy.get((int)_position).get("match key").toString())) {
				rank.setText("#".concat(result_listmapy.get((int)_position).get("winrank").toString()));
				gamename.setText(result_listmapy.get((int)_position).get("game name").toString());
				amtwon.setText(result_listmapy.get((int)_position).get("amount").toString());
				kill.setText(result_listmapy.get((int)_position).get("kills").toString());
				if (!gamename.getText().toString().equals("Player name")) {
					option_linear.setVisibility(View.VISIBLE);
					gamename.setText(gamename.getText().toString());
				} else {
					if (gamename.getText().toString().equals("Player name")) {
						option_linear.setVisibility(View.GONE);
					}
				}
			} else {
				option_linear.setVisibility(View.GONE);
			}
			
			return _view;
		}
	}
}
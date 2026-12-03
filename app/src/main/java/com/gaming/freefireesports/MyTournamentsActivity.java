package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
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
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;


public class MyTournamentsActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private double n1 = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private boolean testMode = false;
	private String unityGameID = "";
	private String placementId = "";
	
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	private ArrayList<String> list = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ListView listview1;
	private LinearLayout linear_empty;
	private ImageView imageview4;
	private TextView textview40;
	private ImageView imageview3;
	private TextView textview5;
	private TextView textview6;
	
	private SharedPreferences Share;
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
	private DatabaseReference all = _firebase.getReference("match");
	private ChildEventListener _all_child_listener;
	private TimerTask t;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.my_tournaments);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		listview1 = findViewById(R.id.listview1);
		linear_empty = findViewById(R.id.linear_empty);
		imageview4 = findViewById(R.id.imageview4);
		textview40 = findViewById(R.id.textview40);
		imageview3 = findViewById(R.id.imageview3);
		textview5 = findViewById(R.id.textview5);
		textview6 = findViewById(R.id.textview6);
		Share = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		fauth = FirebaseAuth.getInstance();
		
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
		listview1.setVisibility(View.VISIBLE);
		linear_empty.setVisibility(View.GONE);
		listview1.setSelector(android.R.color.transparent);
		_data();
		textview40.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/facebooksans.ttf"), 0);
		listview1.setVerticalScrollBarEnabled(false);
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		
	}
	public void _data() {
		listmap2.clear();
		
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null && currentUser.getEmail() != null) {
			
			all.orderByChild("email")
			.equalTo(currentUser.getEmail())
			.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						
						HashMap<String, Object> map = new HashMap<>();
						
						if (_data.hasChild("category")) {
							map.put("category", _data.child("category").getValue().toString());
						}
						if (_data.hasChild("name")) {
							map.put("name", _data.child("name").getValue().toString());
						}
						if (_data.hasChild("status")) {
							map.put("status", _data.child("status").getValue().toString());
						}
						if (_data.hasChild("point")) {
							map.put("point", _data.child("point").getValue().toString());
						}
						if (_data.hasChild("amount")) {
							map.put("amount", _data.child("amount").getValue().toString());
						}
						if (_data.hasChild("time")) {
							map.put("time", _data.child("time").getValue().toString());
						}
						
						listmap2.add(map);
					}
					
					Collections.reverse(listmap2);
					
					if (listmap2.size() == 0) {
						linear_empty.setVisibility(View.VISIBLE);
						listview1.setVisibility(View.GONE);
					} else {
						linear_empty.setVisibility(View.GONE);
						listview1.setVisibility(View.VISIBLE);
					}
					
					listview1.setAdapter(new Listview1Adapter(listmap2));
					((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();
				}
				
				@Override
				public void onCancelled(DatabaseError _databaseError) {
				}
			});
		}
		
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
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#F44336"), Color.parseColor("#F44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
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
				_view = _inflater.inflate(R.layout.status_tournament, null);
			}
			
			final LinearLayout linear6 = _view.findViewById(R.id.linear6);
			final LinearLayout linear21 = _view.findViewById(R.id.linear21);
			final TextView textview23 = _view.findViewById(R.id.textview23);
			final TextView textview24 = _view.findViewById(R.id.textview24);
			final TextView textview25 = _view.findViewById(R.id.textview25);
			final TextView textview26 = _view.findViewById(R.id.textview26);
			final TextView txtIndex = _view.findViewById(R.id.txtIndex);
			final LinearLayout linear22 = _view.findViewById(R.id.linear22);
			final LinearLayout linear23 = _view.findViewById(R.id.linear23);
			final LinearLayout linear24 = _view.findViewById(R.id.linear24);
			final TextView txtTitle = _view.findViewById(R.id.txtTitle);
			final TextView txtDate = _view.findViewById(R.id.txtDate);
			final ImageView imgPaid = _view.findViewById(R.id.imgPaid);
			final TextView txtPaid = _view.findViewById(R.id.txtPaid);
			final ImageView imgWon = _view.findViewById(R.id.imgWon);
			final TextView txtWon = _view.findViewById(R.id.txtWon);
			
			if (_position == 0) {
				linear6.setVisibility(View.VISIBLE);
			} else {
				linear6.setVisibility(View.GONE);
			}
			if (_data.get((int)_position).containsKey("status")) {
				if (_data.get((int)_position).get("status").toString().equals("winner")) {
					linear21.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
					txtIndex.setText(String.valueOf((long)(_position + 1)));
					if (_data.get((int)_position).containsKey("name")) {
						txtTitle.setText(_data.get((int)_position).get("name").toString());
					}
					if (_data.get((int)_position).containsKey("time")) {
						txtDate.setText(_data.get((int)_position).get("time").toString());
					}
					if (_data.get((int)_position).containsKey("amount")) {
						txtWon.setText(_data.get((int)_position).get("amount").toString());
					}
					if (_data.get((int)_position).get("amount").toString().equals("0")) {
						txtPaid.setText("Free");
						txtPaid.setTextColor(0xFF008000);
					} else {
						txtPaid.setText(_data.get((int)_position).get("amount").toString());
						txtPaid.setTextColor(0xFF000000);
					}
				} else {
					if (_data.get((int)_position).get("status").toString().equals("start")) {
						linear21.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
						txtIndex.setText(String.valueOf((long)(_position + 1)));
						if (_data.get((int)_position).containsKey("name")) {
							txtTitle.setText(_data.get((int)_position).get("name").toString());
						}
						if (_data.get((int)_position).containsKey("time")) {
							txtDate.setText(_data.get((int)_position).get("time").toString());
						}
						if (_data.get((int)_position).containsKey("amount")) {
							txtWon.setText(_data.get((int)_position).get("amount").toString());
						}
						if (_data.get((int)_position).get("amount").toString().equals("0")) {
							txtPaid.setText("Free");
							txtPaid.setTextColor(0xFF008000);
						} else {
							txtPaid.setText(_data.get((int)_position).get("amount").toString());
							txtPaid.setTextColor(0xFF000000);
						}
					} else {
						if (_data.get((int)_position).get("status").toString().equals("pending")) {
							linear21.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
							txtIndex.setText(String.valueOf((long)(_position + 1)));
							if (_data.get((int)_position).containsKey("name")) {
								txtTitle.setText(_data.get((int)_position).get("name").toString());
							}
							if (_data.get((int)_position).containsKey("time")) {
								txtDate.setText(_data.get((int)_position).get("time").toString());
							}
							if (_data.get((int)_position).containsKey("amount")) {
								txtWon.setText(_data.get((int)_position).get("amount").toString());
							}
							if (_data.get((int)_position).get("amount").toString().equals("0")) {
								txtPaid.setText("Free");
								txtPaid.setTextColor(0xFF008000);
							} else {
								txtPaid.setText(_data.get((int)_position).get("amount").toString());
								txtPaid.setTextColor(0xFF000000);
							}
						}
					}
				}
			}
			
			return _view;
		}
	}
}
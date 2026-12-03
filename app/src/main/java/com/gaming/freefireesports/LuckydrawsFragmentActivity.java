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

public class LuckydrawsFragmentActivity extends Fragment {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private double n = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private double nn = 0;
	private String key = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap3 = new ArrayList<>();
	private ArrayList<String> joined = new ArrayList<>();
	private ArrayList<String> list = new ArrayList<>();
	
	private LinearLayout linear1;
	private ListView listview1;
	private LinearLayout linear_empty;
	private ImageView imageview3;
	private TextView textview5;
	private TextView textview6;
	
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
	private DatabaseReference luckydraw = _firebase.getReference("luckydraw");
	private ChildEventListener _luckydraw_child_listener;
	private Intent in = new Intent();
	private DatabaseReference all = _firebase.getReference("user");
	private ChildEventListener _all_child_listener;
	private DatabaseReference participants = _firebase.getReference("LDparticipants");
	private ChildEventListener _participants_child_listener;
	
	@NonNull
	@Override
	public View onCreateView(@NonNull LayoutInflater _inflater, @Nullable ViewGroup _container, @Nullable Bundle _savedInstanceState) {
		View _view = _inflater.inflate(R.layout.luckydraws_fragment, _container, false);
		initialize(_savedInstanceState, _view);
		FirebaseApp.initializeApp(getContext());
		initializeLogic();
		return _view;
	}
	
	private void initialize(Bundle _savedInstanceState, View _view) {
		linear1 = _view.findViewById(R.id.linear1);
		listview1 = _view.findViewById(R.id.listview1);
		linear_empty = _view.findViewById(R.id.linear_empty);
		imageview3 = _view.findViewById(R.id.imageview3);
		textview5 = _view.findViewById(R.id.textview5);
		textview6 = _view.findViewById(R.id.textview6);
		fauth = FirebaseAuth.getInstance();
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				
				return true;
			}
		});
		
		_luckydraw_child_listener = new ChildEventListener() {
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
		luckydraw.addChildEventListener(_luckydraw_child_listener);
		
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
		
		_participants_child_listener = new ChildEventListener() {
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
		participants.addChildEventListener(_participants_child_listener);
		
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
		linear_empty.setVisibility(View.GONE);
	}
	
	@Override
	public void onStart() {
		super.onStart();
		_participant();
		_data();
	}
	public void _data() {
		listmap2.clear();
		listmap.clear();
		luckydraw.addListenerForSingleValueEvent(new ValueEventListener() {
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
				for(int _repeat16 = 0; _repeat16 < (int)(listmap.size()); _repeat16++) {
					if (listmap.get((int)n).containsKey("key")) {
						if (listmap.get((int)n).get("status").toString().equals("ongoing")) {
							map = new HashMap<>();
							map.put("status", listmap.get((int)n).get("status").toString());
							map.put("key", listmap.get((int)n).get("key").toString());
							map.put("title", listmap.get((int)n).get("title").toString());
							map.put("time", listmap.get((int)n).get("time").toString());
							map.put("slots", listmap.get((int)n).get("slots").toString());
							map.put("joined", listmap.get((int)n).get("joined").toString());
							map.put("entryfee", listmap.get((int)n).get("entryfee").toString());
							map.put("prizepool", listmap.get((int)n).get("prizepool").toString());
							listmap2.add(map);
							n++;
						} else {
							n++;
						}
					} else {
						n++;
					}
				}
				listview1.setAdapter(new Listview1Adapter(listmap2));
				((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
				if (map.isEmpty()) {
					linear_empty.setVisibility(View.VISIBLE);
					listview1.setVisibility(View.GONE);
				} else {
					linear_empty.setVisibility(View.GONE);
					listview1.setVisibility(View.VISIBLE);
				}
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	
	public void _participant() {
		listmap3.clear();
		list.clear();
		participants.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap3 = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap3.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				nn = 0;
				for(int _repeat13 = 0; _repeat13 < (int)(listmap3.size()); _repeat13++) {
					if (listmap3.get((int)nn).containsKey("user email")) {
						if (listmap3.get((int)nn).get("user email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
							list.add(listmap3.get((int)nn).get("ld key").toString());
							nn++;
						} else {
							nn++;
						}
					} else {
						nn++;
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
			LayoutInflater _inflater = getActivity().getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.ldk, null);
			}
			
			final androidx.cardview.widget.CardView CardView1 = _view.findViewById(R.id.CardView1);
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView title = _view.findViewById(R.id.title);
			final TextView time = _view.findViewById(R.id.time);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final LinearLayout linear92 = _view.findViewById(R.id.linear92);
			final ImageView imageview36 = _view.findViewById(R.id.imageview36);
			final TextView cash1 = _view.findViewById(R.id.cash1);
			final LinearLayout linear5 = _view.findViewById(R.id.linear5);
			final Button button1 = _view.findViewById(R.id.button1);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			final ProgressBar progressbar1 = _view.findViewById(R.id.progressbar1);
			final LinearLayout linear9 = _view.findViewById(R.id.linear9);
			final TextView slotleft = _view.findViewById(R.id.slotleft);
			final TextView joined = _view.findViewById(R.id.joined);
			
			CardView1.setRadius((float)8);
			if (_data.get((int)_position).containsKey("key")) {
				if (list.contains(_data.get((int)_position).get("key").toString())) {
					int[] colorsCRNSG = { Color.parseColor("#00BE00"), Color.parseColor("#00BE00") }; android.graphics.drawable.GradientDrawable CRNSG = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNSG);
					CRNSG.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
					CRNSG.setStroke((int) 0, Color.parseColor("#000000"));
					button1.setElevation((float) 5);
					button1.setBackground(CRNSG);
					
					//Paste this code in (add source directly block) asd block
					//Milz
					button1.setText("Registered");
				} else {
					int[] colorsCRNRP = { Color.parseColor("#0000FF"), Color.parseColor("#0000FF") }; android.graphics.drawable.GradientDrawable CRNRP = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNRP);
					CRNRP.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
					CRNRP.setStroke((int) 0, Color.parseColor("#000000"));
					button1.setElevation((float) 5);
					button1.setBackground(CRNRP);
					
					button1.setText("Register");
				}
				textview1.setVisibility(View.GONE);
				progressbar1.setProgress((int)Double.parseDouble(String.valueOf((long)((100 * Double.parseDouble(_data.get((int)_position).get("joined").toString())) / Double.parseDouble(_data.get((int)_position).get("slots").toString())))));
				title.setText(_data.get((int)_position).get("title").toString());
				if (_data.get((int)_position).get("slots").toString().equals(_data.get((int)_position).get("joined").toString())) {
					slotleft.setText("No spots left!");
					button1.setEnabled(false);
				} else {
					button1.setEnabled(true);
					slotleft.setText("Only ".concat(String.valueOf((long)(Double.parseDouble(_data.get((int)_position).get("slots").toString()) - Double.parseDouble(_data.get((int)_position).get("joined").toString()))).concat(" spots left!")));
				}
				joined.setText(_data.get((int)_position).get("joined").toString().concat("/".concat(_data.get((int)_position).get("slots").toString())));
				time.setText("Result On : ".concat(_data.get((int)_position).get("time").toString()));
				cash1.setText(_data.get((int)_position).get("entryfee").toString());
				int[] colorsCRNBG = { Color.parseColor("#ffffff"), Color.parseColor("#ffffff") }; android.graphics.drawable.GradientDrawable CRNBG = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNBG);
				CRNBG.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
				CRNBG.setStroke((int) 0, Color.parseColor("#000000"));
				linear92.setElevation((float) 5);
				linear92.setBackground(CRNBG);
				
				linear1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						in.setClass(getContext().getApplicationContext(), LuckydrawdetailActivity.class);
						in.putExtra("key", _data.get((int)_position).get("key").toString());
						startActivity(in);
					}
				});
				button1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						in.setClass(getContext().getApplicationContext(), LuckydrawdetailActivity.class);
						in.putExtra("key", _data.get((int)_position).get("key").toString());
						startActivity(in);
					}
				});
			} else {
				
			}
			
			return _view;
		}
	}
}
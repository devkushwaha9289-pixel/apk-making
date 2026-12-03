package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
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
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class LuckydrawdetailActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String tim = "";
	private double nn = 0;
	private String ldkey = "";
	private HashMap<String, Object> map2 = new HashMap<>();
	private String key = "";
	private String userkey = "";
	private String username = "";
	private String trakey = "";
	private String fee = "";
	private String join = "";
	private String edit_text1 = "";
	private double bonuswallet = 0;
	private double depositwallet = 0;
	
	private ArrayList<HashMap<String, Object>> listmap3 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<String> joined = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout tb;
	private ScrollView vscroll1;
	private LinearLayout linear7;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear2;
	private ImageView imageview3;
	private LinearLayout linear13;
	private LinearLayout linear3;
	private LinearLayout linear6;
	private LinearLayout linear4;
	private LinearLayout linear98;
	private CardView CardView1;
	private RecyclerView RecyclerView3;
	private TextView textview2;
	private LinearLayout linear14;
	private LinearLayout linear15;
	private LinearLayout linear17;
	private LinearLayout linear16;
	private LinearLayout linear18;
	private TextView textview14;
	private TextView textview16;
	private TextView textview15;
	private TextView textview17;
	private TextView textview19;
	private TextView textview20;
	private TextView textview5;
	private TextView textview4;
	private TextView textview18;
	private LinearLayout linear8;
	private LinearLayout linear9;
	private LinearLayout linear10;
	private LinearLayout linear11;
	private LinearLayout linear12;
	private TextView days;
	private TextView textview3;
	private TextView hour;
	private TextView textview11;
	private TextView minute;
	private TextView textview12;
	private TextView second;
	private TextView textview13;
	private TextView time2;
	private TextView textview6;
	private LinearLayout linear5;
	private TextView textview7;
	private TextView textview8;
	private ImageView imageview12;
	private TextView textview48;
	private LinearLayout linear87;
	private ImageView imageview9;
	private TextView textview49;
	private TextView textview10;
	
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
	private DatabaseReference luckdraw = _firebase.getReference("luckydraw");
	private ChildEventListener _luckdraw_child_listener;
	private TimerTask TimerCountdown;
	private AlertDialog.Builder my_dialog;
	private DatabaseReference all = _firebase.getReference("user");
	private ChildEventListener _all_child_listener;
	private DatabaseReference participants = _firebase.getReference("LDparticipants");
	private ChildEventListener _participants_child_listener;
	private DatabaseReference trahistory = _firebase.getReference("trahistory");
	private ChildEventListener _trahistory_child_listener;
	private Calendar c = Calendar.getInstance();
	private Intent in = new Intent();
	private AlertDialog.Builder Dialog;
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.luckydrawdetail);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		tb = findViewById(R.id.tb);
		vscroll1 = findViewById(R.id.vscroll1);
		linear7 = findViewById(R.id.linear7);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear2 = findViewById(R.id.linear2);
		imageview3 = findViewById(R.id.imageview3);
		linear13 = findViewById(R.id.linear13);
		linear3 = findViewById(R.id.linear3);
		linear6 = findViewById(R.id.linear6);
		linear4 = findViewById(R.id.linear4);
		linear98 = findViewById(R.id.linear98);
		CardView1 = findViewById(R.id.CardView1);
		RecyclerView3 = findViewById(R.id.RecyclerView3);
		textview2 = findViewById(R.id.textview2);
		linear14 = findViewById(R.id.linear14);
		linear15 = findViewById(R.id.linear15);
		linear17 = findViewById(R.id.linear17);
		linear16 = findViewById(R.id.linear16);
		linear18 = findViewById(R.id.linear18);
		textview14 = findViewById(R.id.textview14);
		textview16 = findViewById(R.id.textview16);
		textview15 = findViewById(R.id.textview15);
		textview17 = findViewById(R.id.textview17);
		textview19 = findViewById(R.id.textview19);
		textview20 = findViewById(R.id.textview20);
		textview5 = findViewById(R.id.textview5);
		textview4 = findViewById(R.id.textview4);
		textview18 = findViewById(R.id.textview18);
		linear8 = findViewById(R.id.linear8);
		linear9 = findViewById(R.id.linear9);
		linear10 = findViewById(R.id.linear10);
		linear11 = findViewById(R.id.linear11);
		linear12 = findViewById(R.id.linear12);
		days = findViewById(R.id.days);
		textview3 = findViewById(R.id.textview3);
		hour = findViewById(R.id.hour);
		textview11 = findViewById(R.id.textview11);
		minute = findViewById(R.id.minute);
		textview12 = findViewById(R.id.textview12);
		second = findViewById(R.id.second);
		textview13 = findViewById(R.id.textview13);
		time2 = findViewById(R.id.time2);
		textview6 = findViewById(R.id.textview6);
		linear5 = findViewById(R.id.linear5);
		textview7 = findViewById(R.id.textview7);
		textview8 = findViewById(R.id.textview8);
		imageview12 = findViewById(R.id.imageview12);
		textview48 = findViewById(R.id.textview48);
		linear87 = findViewById(R.id.linear87);
		imageview9 = findViewById(R.id.imageview9);
		textview49 = findViewById(R.id.textview49);
		textview10 = findViewById(R.id.textview10);
		fauth = FirebaseAuth.getInstance();
		my_dialog = new AlertDialog.Builder(this);
		Dialog = new AlertDialog.Builder(this);
		
		linear7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				View inflated_view = getLayoutInflater().inflate(R.layout.
				dialog_edittext
				, null);
				Dialog.setView(inflated_view);
				final EditText edittext1 = new EditText(LuckydrawdetailActivity.this);
				edittext1.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
				edittext1.setHint("Lucky Draw Number ");
				LinearLayout dialog_linear1 = inflated_view.findViewById(R.id.linear1);
				dialog_linear1.addView(edittext1);
				Dialog.setPositiveButton("NEXT", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						edit_text1= edittext1.getText().toString();
						if ((Double.parseDouble(fee) < depositwallet) || (depositwallet == Double.parseDouble(fee))) {
							c = Calendar.getInstance();
							map = new HashMap<>();
							key = participants.push().getKey();
							map.put("user email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
							map.put("user key", userkey);
							map.put("key", key);
							map.put("ld key", ldkey);
							map.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
							map.put("user name", edit_text1);
							participants.child(key).updateChildren(map);
							map.clear();
							trakey = trahistory.push().getKey();
							map2 = new HashMap<>();
							map2.put("amount", fee);
							map2.put("heading", "Lucky Draw");
							map2.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
							map2.put("jd", "Lucky Draw  ".concat("#".concat(ldkey).concat(" Registration.")));
							map2.put("key", trakey);
							map2.put("details", "extra");
							map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
							trahistory.child(trakey).updateChildren(map2);
							map2.clear();
							map = new HashMap<>();
							map.put("deposit wallet", String.valueOf((long)(depositwallet - Double.parseDouble(fee))));
							All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
							map.clear();
							map2 = new HashMap<>();
							map2.put("joined", String.valueOf((long)(Double.parseDouble(join) + 1)));
							luckdraw.child(ldkey).updateChildren(map2);
							map2.clear();
							
							{
								final AlertDialog alert = my_dialog.show();
								DisplayMetrics screen = new DisplayMetrics();
								getWindowManager().getDefaultDisplay().getMetrics(screen);
								double dp = 30;
								double logicalDensity = screen.density;
								int px = (int) Math.ceil(dp * logicalDensity);
								alert.getWindow().getDecorView().setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)px, Color.parseColor("#FFFFFF")));
								alert.getWindow().getDecorView().setPadding(8,8,8,8);
								alert.show();
								
								alert.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#2196f3"));
								alert.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#2196f3"));
								alert.getButton(AlertDialog.BUTTON_NEUTRAL).setTextColor(Color.parseColor("#2196f3"));
								alert.getButton(AlertDialog.BUTTON_POSITIVE).setAllCaps(false);
								alert.getButton(AlertDialog.BUTTON_NEGATIVE).setAllCaps(false);
								alert.getButton(AlertDialog.BUTTON_NEUTRAL).setAllCaps(false);
								
								View alertBg = alert.getWindow().getDecorView();
								alertBg.setScaleY((float)(0));
								final ObjectAnimator alertAnim1 = new ObjectAnimator();
								alertAnim1.setTarget(alertBg);
								alertAnim1.setPropertyName("scaleY");
								alertAnim1.setFloatValues((float)(1));
								alertAnim1.setDuration((int)(250));
								alertAnim1.start();
								
								alert.setOnDismissListener(new DialogInterface.OnDismissListener() {
									@Override 
									public void onDismiss(DialogInterface dialog) {
										alert.show();
										View alertBg = alert.getWindow().getDecorView();
										final ObjectAnimator alertAnim1 = new ObjectAnimator();
										alertAnim1.setTarget(alertBg);
										alertAnim1.setPropertyName("scaleY");
										alertAnim1.setFloatValues((float)(0));
										alertAnim1.setDuration((int)(250));
										alertAnim1.start();
										final Handler alertDismiss = new Handler(); 
										alertDismiss.postDelayed(new Runnable() {
											@Override 
											public void run() {
												alert.setOnDismissListener(null);
												alert.dismiss(); 
											} 
										}, 250); 
									} 
								});
								
								TextView textT = (TextView)alert.getWindow().getDecorView().findViewById(android.R.id.message);
								textT.setTextColor(Color.parseColor("#000000"));
								
								int titleId = getResources().getIdentifier( "alertTitle", "id", "android" ); 
								
								if (titleId > 0) { 
									TextView dialogTitle = (TextView) alert.getWindow().getDecorView().findViewById(titleId); 
									
									if (dialogTitle != null) {
										dialogTitle.setTextColor(Color.parseColor("#000000"));
									} 
								}
								if (titleId > 0) { 
									TextView dialogTitle = (TextView) alert.getWindow().getDecorView().findViewById(titleId); 
									if (dialogTitle != null) {
										dialogTitle.setGravity(Gravity.CENTER_VERTICAL | Gravity.CENTER_HORIZONTAL);
									}
								}
								textT.setGravity(Gravity.CENTER_VERTICAL | Gravity.CENTER_HORIZONTAL);}
							finish();
						} else {
							SketchwareUtil.showMessage(getApplicationContext(), "Not enough money in your deposit wallet!");
						}
					}
				});
				Dialog.setNeutralButton("CANCEL", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				Dialog.create().show();
			}
		});
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		linear87.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear87.setVisibility(View.GONE);
				RecyclerView3.setVisibility(View.VISIBLE);
				linear98.setVisibility(View.VISIBLE);
			}
		});
		
		_luckdraw_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("key")) {
					if (ldkey.equals(_childValue.get("key").toString())) {
						textview2.setText(_childValue.get("title").toString());
						textview4.setText(_childValue.get("joined").toString().concat("/".concat(_childValue.get("slots").toString())));
						textview16.setText(_childValue.get("prizepool").toString().concat(" Coins"));
						textview17.setText(_childValue.get("entryfee").toString().concat(" Coins"));
						fee = _childValue.get("entryfee").toString();
						join = _childValue.get("joined").toString();
						if (_childValue.containsKey("time")) {
							textview20.setText(_childValue.get("time").toString());
							if (_childValue.get("time").toString().contains("PM")) {
								tim = String.valueOf((long)(12 + Double.parseDouble(_childValue.get("time").toString().substring((int)(14), (int)(16)))));
							} else {
								tim = _childValue.get("time").toString().substring((int)(14), (int)(16));
							}
							try {
								time2.setText(_childValue.get("time").toString().substring((int)(6), (int)(10)).concat("-".concat(_childValue.get("time").toString().substring((int)(3), (int)(5)).concat("-".concat(_childValue.get("time").toString().substring((int)(0), (int)(2)).concat(" ".concat(tim.concat(":".concat(_childValue.get("time").toString().substring((int)(17), (int)(19)).concat(":".concat("00")))))))))));
								_timer();
							} catch (Exception e) {
								
							}
						}
					} else {
						
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("key")) {
					if (ldkey.equals(_childValue.get("key").toString())) {
						textview2.setText(_childValue.get("title").toString());
						textview4.setText(_childValue.get("joined").toString().concat("/".concat(_childValue.get("slots").toString())));
						textview16.setText(_childValue.get("prizepool").toString().concat(" Coins"));
						textview17.setText(_childValue.get("entryfee").toString().concat(" Coins"));
						if (_childValue.containsKey("time")) {
							textview20.setText(_childValue.get("time").toString());
							if (_childValue.get("time").toString().contains("PM")) {
								tim = String.valueOf((long)(12 + Double.parseDouble(_childValue.get("time").toString().substring((int)(14), (int)(16)))));
							} else {
								tim = _childValue.get("time").toString().substring((int)(14), (int)(16));
							}
							try {
								time2.setText(_childValue.get("time").toString().substring((int)(6), (int)(10)).concat("-".concat(_childValue.get("time").toString().substring((int)(3), (int)(5)).concat("-".concat(_childValue.get("time").toString().substring((int)(0), (int)(2)).concat(" ".concat(tim.concat(":".concat(_childValue.get("time").toString().substring((int)(17), (int)(19)).concat(":".concat("00")))))))))));
								_timer();
							} catch (Exception e) {
								
							}
						}
					} else {
						
					}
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
		luckdraw.addChildEventListener(_luckdraw_child_listener);
		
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
				if (_childValue.containsKey("key")) {
					if (_childValue.get("ld key").toString().equals(ldkey)) {
						{
							HashMap<String, Object> _item = new HashMap<>();
							_item.put("user name", _childValue.get("user name").toString());
							listmap.add(_item);
						}
						RecyclerView3.setHasFixedSize(true);
						RecyclerView3.setLayoutManager(new LinearLayoutManager(LuckydrawdetailActivity.this));
						RecyclerView3.setNestedScrollingEnabled(false); // agar ScrollView ke andar hai
						RecyclerView3.setAdapter(new RecyclerView3Adapter(listmap));
						if (_childValue.get("user email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
							linear7.setBackgroundColor(0xFF4CAF50);
							textview10.setText("REGISTERED !");
							linear7.setEnabled(false);
						} else {
							linear7.setBackgroundColor(0xFF40C4FF);
							linear7.setEnabled(true);
							textview10.setText("REGISTER");
						}
					} else {
						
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
		participants.addChildEventListener(_participants_child_listener);
		
		_trahistory_child_listener = new ChildEventListener() {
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
		trahistory.addChildEventListener(_trahistory_child_listener);
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					depositwallet = Double.parseDouble(_childValue.get("deposit wallet").toString());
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
		int[] colorsCRNFA = { Color.parseColor("#ffffff"), Color.parseColor("#ffffff") }; android.graphics.drawable.GradientDrawable CRNFA = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNFA);
		CRNFA.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
		CRNFA.setStroke((int) 0, Color.parseColor("#000000"));
		linear8.setElevation((float) 5);
		linear8.setBackground(CRNFA);
		
		//Paste this code in (add source directly block) asd block
		//Milz
		int[] colorsCRNXJ = { Color.parseColor("#ffffff"), Color.parseColor("#ffffff") }; android.graphics.drawable.GradientDrawable CRNXJ = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNXJ);
		CRNXJ.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
		CRNXJ.setStroke((int) 0, Color.parseColor("#000000"));
		linear16.setElevation((float) 5);
		linear16.setBackground(CRNXJ);
		
		//Paste this code in (add source directly block) asd block
		//Milz
		int[] colorsCRNBG = { Color.parseColor("#ffffff"), Color.parseColor("#ffffff") }; android.graphics.drawable.GradientDrawable CRNBG = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNBG);
		CRNBG.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
		CRNBG.setStroke((int) 0, Color.parseColor("#000000"));
		linear17.setElevation((float) 5);
		linear17.setBackground(CRNBG);
		
		//Paste this code in (add source directly block) asd block
		//Milz
		int[] colorsCRNIW = { Color.parseColor("#ffffff"), Color.parseColor("#ffffff") }; android.graphics.drawable.GradientDrawable CRNIW = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNIW);
		CRNIW.setCornerRadii(new float[]{(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30,(int)30});
		CRNIW.setStroke((int) 0, Color.parseColor("#000000"));
		linear18.setElevation((float) 5);
		linear18.setBackground(CRNIW);
		
		//Paste this code in (add source directly block) asd block
		//Milz
		ldkey = getIntent().getStringExtra("key");
		time2.setVisibility(View.GONE);
		linear98.setVisibility(View.GONE);
		RecyclerView3.setVisibility(View.GONE);
		linear87.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFCFD8DC));
		CardView1.setElevation((float)8);
	}
	
	public void _countDownStart() {
		TimerCountdown = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						try {
							SimpleDateFormat dateFormat = new SimpleDateFormat(FORMAT, Locale.getDefault());
							Date event_date = dateFormat.parse(DATE);
							Date current_date = new Date();
							if (!current_date.after(event_date)) {
								assert event_date != null;
								long diff = event_date.getTime() - current_date.getTime();
								long Days = diff / (24 * 60 * 60 * 1000);
								long Hours = diff / (60 * 60 * 1000) % 24;
								long Minutes = diff / (60 * 1000) % 60;
								long Seconds = diff / 1000 % 60;
								//
								days.setText(String.format(Locale.getDefault(), "%02d", Days));
								hour.setText(String.format(Locale.getDefault(),"%02d", Hours));
								minute.setText(String.format(Locale.getDefault(),"%02d", Minutes));
								second.setText(String.format(Locale.getDefault(),"%02d", Seconds));
							} else {
								if (TimerCountdown!=null) {
									SketchwareUtil.showMessage(getApplicationContext(), "TIME OUT");
									TimerCountdown.cancel();
								}
							}
						} catch (Exception e) { e.printStackTrace();}
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(TimerCountdown, (int)(0), (int)(50));
	}
	private String DATE = "";
	private String FORMAT = "yyyy-MM-dd HH:mm:ss";
	public void noFuction() {
		
	}
	
	
	public void _timer() {
		if (TimerCountdown!=null) {
			TimerCountdown.cancel();
		}
		DATE = time2.getText().toString().trim();
		DATE = time2.getText().toString().trim();
		
		String datePattern = "[0-9]{4,10}+-[0-9]{2}+-[0-9]{2}+ [0-9]{2}+:[0-9]{2}+:[0-9]{2}+";
		if (DATE.matches(datePattern)) {
			DATE = time2.getText().toString();
			
			try {
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(FORMAT, Locale.getDefault());
				Date event_date2 = dateFormat2.parse(DATE);
				Date current_date2 = new Date();
				if (!current_date2.after(event_date2)) {
					if (TimerCountdown!=null) {
						TimerCountdown.cancel();
					}
					_countDownStart();
				}else{
					days.setText("00");
					hour.setText("00");
					minute.setText("00");
					second.setText("00");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			days.setText("00");
			hour.setText("00");
			minute.setText("00");
			second.setText("00");
		}
	}
	
	public class RecyclerView3Adapter extends RecyclerView.Adapter<RecyclerView3Adapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerView3Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.user, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final TextView TextView2 = _view.findViewById(R.id.TextView2);
			
			TextView2.setText("=> TEAM: ".concat(String.valueOf((long)(_position + 1)).concat(", POS: A- ")).concat(_data.get((int)_position).get("user name").toString()));
		}
		
		@Override
		public int getItemCount() {
			return _data.size();
		}
		
		public class ViewHolder extends RecyclerView.ViewHolder {
			public ViewHolder(View v) {
				super(v);
			}
		}
	}
}
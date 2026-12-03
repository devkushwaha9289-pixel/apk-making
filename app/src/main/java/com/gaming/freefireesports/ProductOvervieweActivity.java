package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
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
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.Button;
import android.widget.EditText;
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
import java.text.DecimalFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class ProductOvervieweActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private double Amt = 0;
	private HashMap<String, Object> m = new HashMap<>();
	private double coins = 0;
	private String pro = "";
	private String winningwallet = "";
	private String depositwallet = "";
	private String userkey = "";
	private String key = "";
	private double number = 0;
	
	private ArrayList<String> perlist = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> permap = new ArrayList<>();
	
	private LinearLayout linear10;
	private ScrollView vscroll1;
	private ImageView imageview28;
	private LinearLayout linear12;
	private LinearLayout wallet_layout;
	private ImageView imageview26;
	private TextView users_coin;
	private LinearLayout linear18;
	private ImageView imageview29;
	private LinearLayout linear19;
	private LinearLayout linear20;
	private LinearLayout linear21;
	private LinearLayout linear22;
	private LinearLayout linear34;
	private TextView Name;
	private TextView Discription;
	private LinearLayout linear29;
	private LinearLayout linear30;
	private LinearLayout linear31;
	private LinearLayout linear32;
	private LinearLayout linear33;
	private TextView TextView14;
	private TextView textview13;
	private ImageView imageview30;
	private EditText name;
	private EditText uid;
	private EditText mobile;
	private TextView amt;
	private Button button1;
	private LinearLayout add_cart;
	private LinearLayout buy;
	private ImageView imageview11;
	private TextView textview6;
	private ImageView imageview12;
	private TextView textview7;
	
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private DatabaseReference product_perchased = _firebase.getReference("product_perchased");
	private ChildEventListener _product_perchased_child_listener;
	private AlertDialog.Builder confirmation;
	private SharedPreferences productsp;
	private AlertDialog.Builder insufficient;
	private SharedPreferences data;
	private DatabaseReference All = _firebase.getReference("user ");
	private ChildEventListener _All_child_listener;
	private DatabaseReference all = _firebase.getReference("user ");
	private ChildEventListener _all_child_listener;
	private AlertDialog.Builder d;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.product_overviewe);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear10 = findViewById(R.id.linear10);
		vscroll1 = findViewById(R.id.vscroll1);
		imageview28 = findViewById(R.id.imageview28);
		linear12 = findViewById(R.id.linear12);
		wallet_layout = findViewById(R.id.wallet_layout);
		imageview26 = findViewById(R.id.imageview26);
		users_coin = findViewById(R.id.users_coin);
		linear18 = findViewById(R.id.linear18);
		imageview29 = findViewById(R.id.imageview29);
		linear19 = findViewById(R.id.linear19);
		linear20 = findViewById(R.id.linear20);
		linear21 = findViewById(R.id.linear21);
		linear22 = findViewById(R.id.linear22);
		linear34 = findViewById(R.id.linear34);
		Name = findViewById(R.id.Name);
		Discription = findViewById(R.id.Discription);
		linear29 = findViewById(R.id.linear29);
		linear30 = findViewById(R.id.linear30);
		linear31 = findViewById(R.id.linear31);
		linear32 = findViewById(R.id.linear32);
		linear33 = findViewById(R.id.linear33);
		TextView14 = findViewById(R.id.TextView14);
		textview13 = findViewById(R.id.textview13);
		imageview30 = findViewById(R.id.imageview30);
		name = findViewById(R.id.name);
		uid = findViewById(R.id.uid);
		mobile = findViewById(R.id.mobile);
		amt = findViewById(R.id.amt);
		button1 = findViewById(R.id.button1);
		add_cart = findViewById(R.id.add_cart);
		buy = findViewById(R.id.buy);
		imageview11 = findViewById(R.id.imageview11);
		textview6 = findViewById(R.id.textview6);
		imageview12 = findViewById(R.id.imageview12);
		textview7 = findViewById(R.id.textview7);
		Auth = FirebaseAuth.getInstance();
		confirmation = new AlertDialog.Builder(this);
		productsp = getSharedPreferences("productsp", Activity.MODE_PRIVATE);
		insufficient = new AlertDialog.Builder(this);
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		d = new AlertDialog.Builder(this);
		
		imageview28.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		imageview30.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				confirmation.setTitle("Please fill in your details below before placing the order:");
				confirmation.setMessage("1. Enter your Username (minimum 3 characters).  \n2. Enter your Phone Number (10 digits only).  \n3. Enter your valid Email Address.  \n\nAfter completing the form, press the \"Place Order\" button to submit your details.");
				confirmation.create().show();
			}
		});
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				d.setMessage("Confirm?");
				d.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						if (name.getText().toString().equals("")) {
							SketchwareUtil.showMessage(getApplicationContext(), "ENTER NAME !");
						} else {
							if (uid.getText().toString().equals("")) {
								SketchwareUtil.showMessage(getApplicationContext(), "ENTER UID !");
							} else {
								if (mobile.getText().toString().equals("")) {
									SketchwareUtil.showMessage(getApplicationContext(), "ENTER MOBILE NUMBER !");
								} else {
									if (amt.getText().toString().equals("")) {
										SketchwareUtil.showMessage(getApplicationContext(), "Please enter amount");
									} else {
										if (0 < Double.parseDouble(winningwallet.replace("₹", ""))) {
											if (0 < Double.parseDouble(amt.getText().toString())) {
												try {
													map = new HashMap<>();
													map.put("winning wallet", String.valueOf(number - Double.parseDouble(amt.getText().toString())));
													all.child(userkey).updateChildren(map);
													map.clear();
													SketchwareUtil.showMessage(getApplicationContext(), "successful✅");
													_confirm();
													finish();
												} catch (Exception e) {
													SketchwareUtil.showMessage(getApplicationContext(), "Something went wrong..");
												}
											} else {
												SketchwareUtil.showMessage(getApplicationContext(), "fake balance detective");
											}
										} else {
											SketchwareUtil.showMessage(getApplicationContext(), "Not enough money in your winning wallet");
										}
									}
								}
							}
						}
					}
				});
				d.setNegativeButton("No", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				d.create().show();
			}
		});
		
		_Users_child_listener = new ChildEventListener() {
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
		Users.addChildEventListener(_Users_child_listener);
		
		_product_perchased_child_listener = new ChildEventListener() {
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
		product_perchased.addChildEventListener(_product_perchased_child_listener);
		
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
		
		_all_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("email")) {
					if (_childValue.containsKey("uid")) {
						if (_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
								depositwallet = _childValue.get("deposit wallet").toString();
								winningwallet = _childValue.get("winning wallet").toString();
								userkey = _childValue.get("key").toString();
								users_coin.setText("₹".concat(winningwallet));
							}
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
					if (_childValue.containsKey("uid")) {
						if (_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
								depositwallet = _childValue.get("deposit wallet").toString();
								winningwallet = _childValue.get("winning wallet").toString();
								userkey = _childValue.get("key").toString();
								users_coin.setText("₹".concat(winningwallet));
							}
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
		all.addChildEventListener(_all_child_listener);
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		_ui();
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			final Window window = ProductOvervieweActivity.this.getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(0xFF23283B);
		}
		Name.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/sourcesansprofontd.ttf"), 0);
		Amt = Double.parseDouble(productsp.getString("amt", ""));
		Name.setText(productsp.getString("name", ""));
		Discription.setText(productsp.getString("id", ""));
		amt.setText(productsp.getString("amt", ""));
		Glide.with(getApplicationContext()).load(Uri.parse(productsp.getString("url", ""))).into(imageview29);
		imageview30.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
		TextView14.setVisibility(View.GONE);
	}
	
	public void _confirm() {
		map.clear();
		map = new HashMap<>();
		map.put("name1", name.getText().toString());
		map.put("name2", uid.getText().toString());
		map.put("name3", mobile.getText().toString());
		map.put("name4", productsp.getString("id", ""));
		map.put("name5", productsp.getString("amt", ""));
		product_perchased.push().updateChildren(map);
		_logic();
		name.setText("");
		uid.setText("");
		mobile.setText("");
	}
	
	
	public void _ui() {
		linear31.setElevation((float)10);
		linear32.setElevation((float)10);
		linear33.setElevation((float)10);
		linear31.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		linear33.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		linear32.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		button1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFF5722));
		button1.setElevation((float)10);
		wallet_layout.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)60, 0xFFFFFFFF));
		amt.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFF9800));
	}
	
	
	public void _logic() {
		final AlertDialog Dialog = new AlertDialog.Builder(ProductOvervieweActivity.this).create();
		View inflate = getLayoutInflater().inflate(R.layout.buy,null); 
		Dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
		Dialog.setView(inflate);
		
		TextView textview1 = (TextView) inflate.findViewById(R.id.textview1);
		textview1.setText("We have received your request, your product will be added soon");
		LinearLayout linear1 = (LinearLayout) inflate.findViewById(R.id.linear1);
		{
			android.graphics.drawable.GradientDrawable SketchUi = new android.graphics.drawable.GradientDrawable();
			int d = (int) getApplicationContext().getResources().getDisplayMetrics().density;
			SketchUi.setColor(0xFFFFFFFF);
			SketchUi.setCornerRadius(d*9);
			linear1.setElevation(d*1);
			linear1.setBackground(SketchUi);
		}
		dialog.show();
	}
	
}
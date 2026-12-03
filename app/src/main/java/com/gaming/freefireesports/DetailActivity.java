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
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.style.DynamicDrawableSpan;
import android.text.method.LinkMovementMethod;
import android.content.Context; // Needed for getResources() in BlurringSpan

//For nested scrollview, not important.
import androidx.core.widget.NestedScrollView;

import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	// Define patterns for each styling symbol
	private Context context;
	static Pattern boldPattern = Pattern.compile("\\*\\*([^\\*]+)\\*\\*");
	static Pattern italicPattern = Pattern.compile("_\\*([^\\*]+)\\*_");
	static Pattern blurPattern = Pattern.compile("\\|\\|([^|]+)\\|\\|");
	static Pattern underlinePattern = Pattern.compile("__([^_]+)__");
	static Pattern boldItalicPattern = Pattern.compile("\\*\\*\\*([^\\*]+)\\*\\*\\*");
	static Pattern strikeThroughPattern = Pattern.compile("~~([^~]+)~~");
	static Pattern clrGreenPattern = Pattern.compile("<clr_green>([^<]+)<clr_green>");
	static Pattern clrWhitePattern = Pattern.compile("<clr_white>([^<]+)<clr_white>");
	static Pattern clrRedPattern = Pattern.compile("<clr_red>([^<]+)<clr_red>");
	static Pattern clrYellowPattern = Pattern.compile("<clr_yellow>([^<]+)<clr_yellow>");
	static Pattern clrBluePattern = Pattern.compile("<clr_blue>([^<]+)<clr_blue>");
	static Pattern clrAccentPattern = Pattern.compile("<clr_accent>([^<]+)<clr_accent>");
	static Pattern bgAccentPattern = Pattern.compile("<bg_accent>([^<]+)<bg_accent>");
	static Pattern bgRedPattern = Pattern.compile("<bg_red>([^<]+)<bg_red>");
	static Pattern fontPattern = Pattern.compile("<custom_font>([^<]+)<custom_font>");
	static Pattern fontSizeHugePattern = Pattern.compile("<h>([^<]+)<h>");
	static Pattern fontSizeBigPattern = Pattern.compile("<b>([^<]+)<b>");
	static Pattern fontSizeMediumPattern = Pattern.compile("<m>([^<]+)<m>");
	static Pattern fontSizeSmallPattern = Pattern.compile("<s>([^<]+)<s>");
	static Pattern bulletPattern = Pattern.compile("- ([^- ]+)");
	static Pattern quotePattern = Pattern.compile("“([^“]+)”");
	static Pattern customTextColorPattern = Pattern.compile("<custom_color=\"#?([a-fA-F0-9]{8})\">(.*?)</custom_color>");
	static Pattern customBackgroundColorPattern = Pattern.compile("<custom_bgClr=\"#?([a-fA-F0-9]{8})\">(.*?)</custom_bgClr>");
	static Pattern clickableLinkPattern = Pattern.compile("\\[(.*?)\\]\\(link=\"(.*?)\"\\)");
	private double n1 = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private String left = "";
	private String matchrul = "";
	private double player = 0;
	private String no_join = "";
	private String category1 = "";
	private String key1 = "";
	private String money3 = "";
	private String money4 = "";
	private String ALREADY_JOINED = "";
	private String email = "";
	
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> personal_data = new ArrayList<>();
	
	private LinearLayout main_layout;
	private LinearLayout main_multi_layout;
	private LinearLayout buttom_bar_layout;
	private ScrollView ScrollView1;
	private LinearLayout Info_layout;
	private ImageView banner;
	private TextView tittle;
	private LinearLayout LinearLayout104;
	private LinearLayout linear120;
	private LinearLayout linear124;
	private TextView textview33;
	private LinearLayout linear126;
	private TextView textview38;
	private TextView textview39;
	private TextView textview60;
	private LinearLayout linear135;
	private LinearLayout LinearLayout136;
	private RecyclerView RecyclerView3;
	private LinearLayout linear38;
	private LinearLayout linear108;
	private LinearLayout linear109;
	private TextView textview6;
	private TextView type;
	private TextView textview7;
	private TextView Version;
	private TextView textview9;
	private TextView mAP_;
	private LinearLayout linear121;
	private LinearLayout linear122;
	private TextView textview25;
	private TextView MatchType;
	private TextView textview27;
	private ImageView ImageView1;
	private TextView Entry;
	private LinearLayout linear125;
	private TextView textview31;
	private TextView time;
	private LinearLayout price_bo;
	private TextView textview37;
	private ImageView ImageView2;
	private TextView textview62;
	private ImageView ImageView3;
	private TextView textview61;
	private LinearLayout linear132;
	private LinearLayout linear133;
	private LinearLayout linear134;
	private TextView textview56;
	private TextView textview57;
	
	private Intent i = new Intent();
	private DatabaseReference All = _firebase.getReference("Matches");
	private ChildEventListener _All_child_listener;
	private DatabaseReference all = _firebase.getReference("match");
	private ChildEventListener _all_child_listener;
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
	private DatabaseReference matchrule = _firebase.getReference("matchrule");
	private ChildEventListener _matchrule_child_listener;
	private DatabaseReference participants = _firebase.getReference("LDparticipants");
	private ChildEventListener _participants_child_listener;
	private DatabaseReference user = _firebase.getReference("match");
	private ChildEventListener _user_child_listener;
	private DatabaseReference personal_d = _firebase.getReference("user");
	private ChildEventListener _personal_d_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.detail);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		main_layout = findViewById(R.id.main_layout);
		main_multi_layout = findViewById(R.id.main_multi_layout);
		buttom_bar_layout = findViewById(R.id.buttom_bar_layout);
		ScrollView1 = findViewById(R.id.ScrollView1);
		Info_layout = findViewById(R.id.Info_layout);
		banner = findViewById(R.id.banner);
		tittle = findViewById(R.id.tittle);
		LinearLayout104 = findViewById(R.id.LinearLayout104);
		linear120 = findViewById(R.id.linear120);
		linear124 = findViewById(R.id.linear124);
		textview33 = findViewById(R.id.textview33);
		linear126 = findViewById(R.id.linear126);
		textview38 = findViewById(R.id.textview38);
		textview39 = findViewById(R.id.textview39);
		textview60 = findViewById(R.id.textview60);
		linear135 = findViewById(R.id.linear135);
		LinearLayout136 = findViewById(R.id.LinearLayout136);
		RecyclerView3 = findViewById(R.id.RecyclerView3);
		linear38 = findViewById(R.id.linear38);
		linear108 = findViewById(R.id.linear108);
		linear109 = findViewById(R.id.linear109);
		textview6 = findViewById(R.id.textview6);
		type = findViewById(R.id.type);
		textview7 = findViewById(R.id.textview7);
		Version = findViewById(R.id.Version);
		textview9 = findViewById(R.id.textview9);
		mAP_ = findViewById(R.id.mAP_);
		linear121 = findViewById(R.id.linear121);
		linear122 = findViewById(R.id.linear122);
		textview25 = findViewById(R.id.textview25);
		MatchType = findViewById(R.id.MatchType);
		textview27 = findViewById(R.id.textview27);
		ImageView1 = findViewById(R.id.ImageView1);
		Entry = findViewById(R.id.Entry);
		linear125 = findViewById(R.id.linear125);
		textview31 = findViewById(R.id.textview31);
		time = findViewById(R.id.time);
		price_bo = findViewById(R.id.price_bo);
		textview37 = findViewById(R.id.textview37);
		ImageView2 = findViewById(R.id.ImageView2);
		textview62 = findViewById(R.id.textview62);
		ImageView3 = findViewById(R.id.ImageView3);
		textview61 = findViewById(R.id.textview61);
		linear132 = findViewById(R.id.linear132);
		linear133 = findViewById(R.id.linear133);
		linear134 = findViewById(R.id.linear134);
		textview56 = findViewById(R.id.textview56);
		textview57 = findViewById(R.id.textview57);
		fauth = FirebaseAuth.getInstance();
		
		linear135.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				linear135.setVisibility(View.GONE);
				LinearLayout136.setVisibility(View.VISIBLE);
				RecyclerView3.setVisibility(View.VISIBLE);
				RecyclerView3.setHasFixedSize(true);
				RecyclerView3.setLayoutManager(
				new LinearLayoutManager(DetailActivity.this)
				);
				RecyclerView3.setNestedScrollingEnabled(false);
				
				RecyclerView3.setAdapter(
				new RecyclerView3Adapter(listmap)
				);
			}
		});
		
		textview61.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		linear133.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if ("pending".equals(getIntent().getStringExtra("batao"))) {
					final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog =
					new com.google.android.material.bottomsheet.BottomSheetDialog(DetailActivity.this);
					
					View bottomSheetView = getLayoutInflater().inflate(R.layout.view_entry, null);
					bottomSheetDialog.setContentView(bottomSheetView);
					
					bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet)
					.setBackgroundResource(android.R.color.transparent);
					
					// --- TextView ---
					TextView textview1 = bottomSheetView.findViewById(R.id.textview1);
					
					// 🔥 GAP FIX (MAIN)
					textview1.setIncludeFontPadding(false);
					textview1.setLineSpacing(0f, 1.0f);
					textview1.setTextSize(13);
					textview1.setTypeface(Typeface.MONOSPACE);
					
					StringBuilder builder = new StringBuilder();
					
					if (personal_data != null && !personal_data.isEmpty()) {
						for (int i = 0; i < personal_data.size(); i++) {
							
							HashMap<String, Object> item = personal_data.get(i);
							String name = item.get("game name") != null
							? item.get("game name").toString().replace("\n", "")
							: "";
							
							String line = String.format(
							"=> TEAM:%-3s POS:%-2s %s",
							(i + 1),
							"A",
							name
							);
							
							builder.append(line).append("\n");
						}
						
						if (builder.length() > 0) {
							builder.deleteCharAt(builder.length() - 1);
						}
						
						textview1.setText(builder.toString());
						
					} else {
						textview1.setText("");
					}
					
					// --- Background Design ---
					LinearLayout bg = bottomSheetView.findViewById(R.id.bg);
					LinearLayout po = bottomSheetView.findViewById(R.id.po);
					
					GradientDrawable gd = new GradientDrawable();
					gd.setColor(Color.WHITE);
					gd.setCornerRadius(30f);
					po.setBackground(gd);
					
					// --- Top Red Header ---
					LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
					
					GradientDrawable gd1 = new GradientDrawable();
					gd1.setColor(Color.parseColor("#D50000"));
					gd1.setCornerRadii(new float[]{
						30,30,
						30,30,
						0,0,
						0,0
					});
					top_container.setBackground(gd1);
					
					// --- Close Button ---
					LinearLayout LinearLayout1 = bottomSheetView.findViewById(R.id.LinearLayout1);
					LinearLayout1.setOnClickListener(new View.OnClickListener() {
						@Override
						public void onClick(View v) {
							bottomSheetDialog.dismiss();
						}
					});
					
					bottomSheetDialog.setCancelable(true);
					bottomSheetDialog.show();
				} else {
					if ("start".equals(getIntent().getStringExtra("batao"))) {
						
					} else {
						
					}
				}
			}
		});
		
		linear134.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if ("ALREADY JOINED".equals(ALREADY_JOINED)) {
					
				} else {
					if (left.equals("0")) {
						SketchwareUtil.showMessage(getApplicationContext(), "Sorry Slots Are Full!");
					} else {
						i.setClass(getApplicationContext(), JoinActivity.class);
						i.putExtra("joinfee", Entry.getText().toString());
						i.putExtra("category", category1);
						i.putExtra("type", type.getText().toString());
						i.putExtra("key", key1);
						i.putExtra("money3", money3);
						i.putExtra("money4", money4);
						startActivity(i);
					}
				}
			}
		});
		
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
		
		_matchrule_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.contains(getIntent().getStringExtra("category"))) {
					if (_childValue.containsKey("match rule")) {
						if (_childValue.get("match rule").toString().equals("")) {
							
						} else {
							matchrul = _childValue.get("match rule").toString();
							_spannableTextView(matchrul, textview39);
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
		matchrule.addChildEventListener(_matchrule_child_listener);
		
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
		
		_user_child_listener = new ChildEventListener() {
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
		user.addChildEventListener(_user_child_listener);
		
		_personal_d_child_listener = new ChildEventListener() {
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
		personal_d.addChildEventListener(_personal_d_child_listener);
		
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
		RecyclerView3.setAdapter(new RecyclerView3Adapter(listmap));
		_play_data();
		linear135.setVisibility(View.VISIBLE);
		RecyclerView3.setVisibility(View.GONE);
		LinearLayout136.setVisibility(View.GONE);
		textview37.setText(getIntent().getStringExtra("money2"));
		getWindow().getDecorView().setSystemUiVisibility( View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
		
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			Window w = this.getWindow();
			w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			w.setStatusBarColor(Color.parseColor("#33000000"));
		}
		linear121.setElevation((float)5);
		linear122.setElevation((float)5);
		linear38.setElevation((float)5);
		linear108.setElevation((float)5);
		linear109.setElevation((float)5);
		linear125.setElevation((float)5);
		linear121.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		linear122.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		linear125.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		linear108.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		linear38.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		linear109.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		price_bo.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)5, 0xFFFFFFFF));
		price_bo.setElevation((float)5);
		linear135.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFCFD8DC));
		if ("pending".equals(getIntent().getStringExtra("batao"))) {
			no_join = "You haven't yet joined this match. Go ahead and join now!";
			if (getIntent().hasExtra("join")) {
				if (getIntent().getStringExtra("join").equals("yes")) {
					if (getIntent().hasExtra("room id")) {
						textview57.setText("ALREADY JOINED");
						no_join = "joint successful";
						ALREADY_JOINED = "ALREADY JOINED";
						i.setClass(getApplicationContext(), TimeCountdownActivity.class);
						i.putExtra("key", getIntent().getStringExtra("key"));
						i.putExtra("room id", getIntent().getStringExtra("room id"));
						i.putExtra("room password", getIntent().getStringExtra("room password"));
						i.putExtra("time", getIntent().getStringExtra("time"));
						i.putExtra("category", getIntent().getStringExtra("category"));
						i.putExtra("money1", getIntent().getStringExtra("money1"));
						i.putExtra("money2", getIntent().getStringExtra("money2"));
						i.putExtra("mop", "joint successful");
						startActivity(i);
						finish();
					} else {
						
					}
				} else {
					
				}
			} else {
				
			}
		} else {
			if ("start".equals(getIntent().getStringExtra("batao"))) {
				linear134.setVisibility(View.GONE);
				textview56.setText("SPECTATE");
				if (getIntent().hasExtra("join")) {
					if (getIntent().getStringExtra("join").equals("yes")) {
						if (getIntent().hasExtra("room id")) {
							ALREADY_JOINED = "ALREADY JOINED";
							textview57.setText("ALREADY JOINED");
							i.setClass(getApplicationContext(), TimeCountdownActivity.class);
							i.putExtra("key", getIntent().getStringExtra("key"));
							i.putExtra("room id", getIntent().getStringExtra("room id"));
							i.putExtra("room password", getIntent().getStringExtra("room password"));
							i.putExtra("time", getIntent().getStringExtra("time"));
							i.putExtra("category", getIntent().getStringExtra("category"));
							i.putExtra("money1", getIntent().getStringExtra("money1"));
							i.putExtra("money2", getIntent().getStringExtra("money2"));
							i.putExtra("mop", "joint successful");
							startActivity(i);
							finish();
						} else {
							
						}
					} else {
						
					}
				} else {
					
				}
			} else {
				if ("done".equals(getIntent().getStringExtra("batao"))) {
					i.setClass(getApplicationContext(), Result2Activity.class);
					i.putExtra("key", getIntent().getStringExtra("key"));
					i.putExtra("time", getIntent().getStringExtra("time"));
					i.putExtra("joinfee", getIntent().getStringExtra("joinfee"));
					i.putExtra("name", getIntent().getStringExtra("name"));
					i.putExtra("total prize", getIntent().getStringExtra("total prize"));
					i.putExtra("per kill", getIntent().getStringExtra("per kill"));
					i.putExtra("type", getIntent().getStringExtra("type"));
					i.putExtra("category", getIntent().getStringExtra("category"));
					i.putExtra("money1", getIntent().getStringExtra("money1"));
					i.putExtra("money2", getIntent().getStringExtra("money2"));
					startActivity(i);
					finish();
				} else {
					
				}
			}
		}
		if ("ALREADY JOINED".equals(getIntent().getStringExtra("ALREADY JOINED"))) {
			ALREADY_JOINED = "ALREADY JOINED";
			textview57.setText("ALREADY JOINED");
		} else {
			
		}
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	
	@Override
	public void onResume() {
		super.onResume();
		_data_padane_wala_block();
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
	
	
	public void _data() {
		
	}
	
	
	public void _loadingdialog(final boolean _ifShow, final String _title) {
		
	}
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#F44336"), Color.parseColor("#F44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _uiprofilebutton(final View _view) {
		int[] colorsCRNXY = { Color.parseColor("#FFD700"), Color.parseColor("#FFD700") }; android.graphics.drawable.GradientDrawable CRNXY = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNXY);
		CRNXY.setCornerRadii(new float[]{(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110});
		CRNXY.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 5);
		_view.setBackground(CRNXY);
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
	
	
	public void _spannableTextView(final String _str, final TextView _textView) {
		int colorAccent = getResources().getColor(R.color.colorAccent);
		int colorPrimary = getResources().getColor(R.color.colorPrimary);
		List<StyleSpan> boldPatterns = new ArrayList<>();
		List<StyleSpan> italicPatterns = new ArrayList<>();
		List<MaskFilterSpan> blurPatterns = new ArrayList<>();
		List<UnderlineSpan> underlinePatterns = new ArrayList<>();
		List<StyleSpan> boldItalicPatterns = new ArrayList<>();
		List<StrikethroughSpan> strikeThroughPatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrGreenPatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrWhitePatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrRedPatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrBluePatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrYellowPatterns = new ArrayList<>();
		List<ForegroundColorSpan> clrAccentPatterns = new ArrayList<>();
		List<BackgroundColorSpan> bgAccentPatterns = new ArrayList<>();
		List<BackgroundColorSpan> bgRedPatterns = new ArrayList<>();
		List<CustomTypefaceSpan> fontPatterns = new ArrayList<>();
		//
		List<AbsoluteSizeSpan> fontSizeHugePatterns = new ArrayList<>();
		List<AbsoluteSizeSpan> fontSizeBigPatterns = new ArrayList<>();
		List<AbsoluteSizeSpan> fontSizeMediumPatterns = new ArrayList<>();
		List<AbsoluteSizeSpan> fontSizeSmallPatterns = new ArrayList<>();
		//
		List<BulletSpan> bulletPatterns = new ArrayList<>();
		List<QuoteSpan> quotePatterns = new ArrayList<>();
		//
		List<ForegroundColorSpan> customTextColorPatterns = new ArrayList<>();
		List<BackgroundColorSpan> customBackgroundColorPatterns = new ArrayList<>();
		List<URLSpan> clickableLinkPatterns = new ArrayList<>();
		
		
		int hugeSize = 32;
		int bigSize = 24;
		int mediumSize = 18;
		int smallSize = 12;
		Typeface typeface = Typeface.createFromAsset(getAssets(), "fonts/facebooksans.ttf");
		String inputText = _str;
		
		SpannableStringBuilder spannable = new SpannableStringBuilder(inputText);
		
		// Apply styling using matchers
		
		//Bold Span.
		Matcher matcher = boldPattern.matcher(inputText);
		while (matcher.find()) {
			StyleSpan span1 = new StyleSpan(Typeface.BOLD);
			spannable.setSpan(span1, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			boldPatterns.add(span1);
		}
		
		//Colored Clickable Span. (Links)
		matcher = clickableLinkPattern.matcher(inputText);
		while (matcher.find()) {
			int start = matcher.start(1); 
			int end = matcher.end(1);
			String link =matcher.group(2);
			URLSpan clickSpan = new android.text.style.URLSpan(link);
			spannable.setSpan(clickSpan, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			spannable.setSpan(new ForegroundColorSpan(colorPrimary), matcher.start(), matcher.end(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
			clickableLinkPatterns.add(clickSpan);
		}
		
		//Custom Font Span. (with Typeface)
		matcher = fontPattern.matcher(inputText);
		while (matcher.find()) {
			CustomTypefaceSpan spanFont = new CustomTypefaceSpan("", typeface);
			spannable.setSpan(spanFont, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
			fontPatterns.add(spanFont);
		}
		
		//HUGE FONT SIZE
		matcher = fontSizeHugePattern.matcher(inputText);
		while (matcher.find()) {
			AbsoluteSizeSpan spanSizeHuge = new AbsoluteSizeSpan(hugeSize, true); // Uses sp so it should change it's size depending on the default device's font size.
			spannable.setSpan(spanSizeHuge, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
			fontSizeHugePatterns.add(spanSizeHuge);
		}
		
		//BIG FONT SIZE
		matcher = fontSizeBigPattern.matcher(inputText);
		while (matcher.find()) {
			AbsoluteSizeSpan spanSizeBig = new AbsoluteSizeSpan(bigSize, true); // Uses sp so it should change it's size depending on the default device's font size.
			spannable.setSpan(spanSizeBig, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
			fontSizeBigPatterns.add(spanSizeBig);
		}
		
		//MEDIUM FONT SIZE
		matcher = fontSizeMediumPattern.matcher(inputText);
		while (matcher.find()) {
			AbsoluteSizeSpan spanSizeMedium = new AbsoluteSizeSpan(mediumSize, true); // Uses sp so it should change it's size depending on the default device's font size.
			spannable.setSpan(spanSizeMedium, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
			fontSizeMediumPatterns.add(spanSizeMedium);
		}
		
		//SMALL FONT SIZE
		matcher = fontSizeSmallPattern.matcher(inputText);
		while (matcher.find()) {
			AbsoluteSizeSpan spanSizeSmall = new AbsoluteSizeSpan(smallSize, true); // Uses sp so it should change it's size depending on the default device's font size.
			spannable.setSpan(spanSizeSmall, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
			fontSizeSmallPatterns.add(spanSizeSmall);
		}
		
		//Italic Span
		matcher = italicPattern.matcher(inputText);
		while (matcher.find()) {
			StyleSpan span2 = new StyleSpan(Typeface.ITALIC);
			spannable.setSpan(span2, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			italicPatterns.add(span2);
		}
		
		//Bullet Span
		matcher = bulletPattern.matcher(inputText);
		while (matcher.find()) {
			BulletSpan bulletSpan = new BulletSpan(30, colorAccent, 10);
			spannable.setSpan(bulletSpan, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			bulletPatterns.add(bulletSpan);
		}
		
		//Quote Span
		matcher = quotePattern.matcher(inputText);
		while (matcher.find()) {
			QuoteSpan quoteSpan = new QuoteSpan(colorPrimary, 10, 30);
			spannable.setSpan(quoteSpan, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			quotePatterns.add(quoteSpan);
		}
		
		//Custom Colored Span
		matcher = customTextColorPattern.matcher(inputText);
		while (matcher.find()) {
			String colorString = matcher.group(1);
			int color = Color.parseColor("#" + colorString);
			String innerText = matcher.group(2);
			ForegroundColorSpan customClrSpan = new ForegroundColorSpan(color);
			spannable.setSpan(customClrSpan, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			customTextColorPatterns.add(customClrSpan);
		}
		
		//Custom Background Colored Span
		matcher = customBackgroundColorPattern.matcher(inputText);
		while (matcher.find()) {
			String colorString = matcher.group(1);
			int color = Color.parseColor("#" + colorString);
			String innerText = matcher.group(2);
			BackgroundColorSpan customBGClrSpan = new BackgroundColorSpan(color);
			spannable.setSpan(customBGClrSpan, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			customBackgroundColorPatterns.add(customBGClrSpan);
		}
		
		//blue-colored Span
		matcher = clrBluePattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan spanBlue = new ForegroundColorSpan(Color.parseColor("#2196f3"));
			spannable.setSpan(spanBlue, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrBluePatterns.add(spanBlue);
		}
		
		//yellow-colored Span
		matcher = clrYellowPattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan spanYellow = new ForegroundColorSpan(Color.parseColor("#ff9800"));
			spannable.setSpan(spanYellow, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrYellowPatterns.add(spanYellow);
		}
		
		//Blur Span (Mask Filter)
		matcher = blurPattern.matcher(inputText);
		while (matcher.find()) {
			MaskFilterSpan span3 = new MaskFilterSpan(new BlurMaskFilter(15, BlurMaskFilter.Blur.NORMAL));
			spannable.setSpan(span3, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			blurPatterns.add(span3);
		}
		
		//Underline Span
		matcher = underlinePattern.matcher(inputText);
		while (matcher.find()) {
			UnderlineSpan span4 = new UnderlineSpan();
			spannable.setSpan(span4, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			underlinePatterns.add(span4);
		}
		
		//Bold Italic Span
		matcher = boldItalicPattern.matcher(inputText);
		while (matcher.find()) {
			StyleSpan span5 = new StyleSpan(Typeface.BOLD_ITALIC);
			spannable.setSpan(span5, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			boldItalicPatterns.add(span5);
		}
		
		//Strikethrough Span
		matcher = strikeThroughPattern.matcher(inputText);
		while (matcher.find()) {
			StrikethroughSpan span6 = new StrikethroughSpan();;
			spannable.setSpan(span6, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			strikeThroughPatterns.add(span6);
		}
		
		//green-colored Span
		matcher = clrGreenPattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan span7 = new ForegroundColorSpan(Color.GREEN);
			spannable.setSpan(span7, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrGreenPatterns.add(span7);
		}
		
		//white-colored Span
		matcher = clrWhitePattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan spanWhite = new ForegroundColorSpan(Color.WHITE);
			spannable.setSpan(spanWhite, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrWhitePatterns.add(spanWhite);
		}
		
		//red-colored Span
		matcher = clrRedPattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan span8 = new ForegroundColorSpan(Color.RED);
			spannable.setSpan(span8, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrRedPatterns.add(span8);
		}
		
		//accent-colored Span
		matcher = clrAccentPattern.matcher(inputText);
		while (matcher.find()) {
			ForegroundColorSpan span9 = new ForegroundColorSpan(colorAccent);
			spannable.setSpan(span9, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			clrAccentPatterns.add(span9);
		}
		
		//Background with colorAccent
		matcher = bgAccentPattern.matcher(inputText);
		while (matcher.find()) {
			BackgroundColorSpan span10 = new BackgroundColorSpan(colorAccent);
			spannable.setSpan(span10, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			bgAccentPatterns.add(span10);
		}
		
		//Red Background
		matcher = bgRedPattern.matcher(inputText);
		while (matcher.find()) {
			BackgroundColorSpan span11 = new BackgroundColorSpan(Color.RED);
			spannable.setSpan(span11, matcher.start(), matcher.end(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
			bgRedPatterns.add(span11);
		}
		
		// Remove styling symbols
		for (QuoteSpan quoteSpan : quotePatterns) {
			spannable.replace(spannable.getSpanStart(quoteSpan), spannable.getSpanStart(quoteSpan) + 1, "");
			spannable.replace(spannable.getSpanEnd(quoteSpan) - 1, spannable.getSpanEnd(quoteSpan), "");
		}
		
		for (BulletSpan bulletSpan : bulletPatterns) {
			spannable.replace(spannable.getSpanStart(bulletSpan), spannable.getSpanStart(bulletSpan) + 2, "");
			//spannable.replace(spannable.getSpanEnd(bulletSpan) - 0, spannable.getSpanEnd(bulletSpan), "");
		}
		
		for (StyleSpan span1 : boldPatterns) {
			spannable.replace(spannable.getSpanStart(span1), spannable.getSpanStart(span1) + 2, "");
			spannable.replace(spannable.getSpanEnd(span1) - 2, spannable.getSpanEnd(span1), "");
		}
		
		for (StyleSpan span2 : italicPatterns) {
			spannable.replace(spannable.getSpanStart(span2), spannable.getSpanStart(span2) + 2, "");
			spannable.replace(spannable.getSpanEnd(span2) - 2, spannable.getSpanEnd(span2), "");
		}
		
		for (MaskFilterSpan span3 : blurPatterns) {
			spannable.replace(spannable.getSpanStart(span3), spannable.getSpanStart(span3) + 2, "");
			spannable.replace(spannable.getSpanEnd(span3) - 2, spannable.getSpanEnd(span3), "");
		}
		
		for (UnderlineSpan span4 : underlinePatterns) {
			spannable.replace(spannable.getSpanStart(span4), spannable.getSpanStart(span4) + 2, "");
			spannable.replace(spannable.getSpanEnd(span4) - 2, spannable.getSpanEnd(span4), "");
		}
		
		for (StyleSpan span5 : boldItalicPatterns) {
			spannable.replace(spannable.getSpanStart(span5), spannable.getSpanStart(span5) + 1, "");
			spannable.replace(spannable.getSpanEnd(span5) - 1, spannable.getSpanEnd(span5), "");
		}
		
		for (StrikethroughSpan span6 : strikeThroughPatterns) {
			spannable.replace(spannable.getSpanStart(span6), spannable.getSpanStart(span6) + 2, "");
			spannable.replace(spannable.getSpanEnd(span6) - 2, spannable.getSpanEnd(span6), "");
		}
		
		for (ForegroundColorSpan customClrSpan : customTextColorPatterns) {
			spannable.replace(spannable.getSpanStart(customClrSpan), spannable.getSpanStart(customClrSpan) + 26, "");
			spannable.replace(spannable.getSpanEnd(customClrSpan) - 15, spannable.getSpanEnd(customClrSpan), "");
		}
		
		for (BackgroundColorSpan customBGClrSpan : customBackgroundColorPatterns) {
			spannable.replace(spannable.getSpanStart(customBGClrSpan), spannable.getSpanStart(customBGClrSpan) + 26, "");
			spannable.replace(spannable.getSpanEnd(customBGClrSpan) - 15, spannable.getSpanEnd(customBGClrSpan), "");
		}
		
		for (ForegroundColorSpan span7 : clrGreenPatterns) {
			spannable.replace(spannable.getSpanStart(span7), spannable.getSpanStart(span7) + 11, "");
			spannable.replace(spannable.getSpanEnd(span7) - 11, spannable.getSpanEnd(span7), "");
		}
		
		for (ForegroundColorSpan spanWhite : clrWhitePatterns) {
			spannable.replace(spannable.getSpanStart(spanWhite), spannable.getSpanStart(spanWhite) + 11, "");
			spannable.replace(spannable.getSpanEnd(spanWhite) - 11, spannable.getSpanEnd(spanWhite), "");
		}
		
		for (ForegroundColorSpan span8 : clrRedPatterns) {
			spannable.replace(spannable.getSpanStart(span8), spannable.getSpanStart(span8) + 9, "");
			spannable.replace(spannable.getSpanEnd(span8) - 9, spannable.getSpanEnd(span8), "");
		}
		
		for (ForegroundColorSpan spanBlue : clrBluePatterns) {
			spannable.replace(spannable.getSpanStart(spanBlue), spannable.getSpanStart(spanBlue) + 10, "");
			spannable.replace(spannable.getSpanEnd(spanBlue) - 10, spannable.getSpanEnd(spanBlue), "");
		}
		
		for (ForegroundColorSpan spanYellow : clrYellowPatterns) {
			spannable.replace(spannable.getSpanStart(spanYellow), spannable.getSpanStart(spanYellow) + 12, "");
			spannable.replace(spannable.getSpanEnd(spanYellow) - 12, spannable.getSpanEnd(spanYellow), "");
		}
		
		for (ForegroundColorSpan span9 : clrAccentPatterns) {
			spannable.replace(spannable.getSpanStart(span9), spannable.getSpanStart(span9) + 12, "");
			spannable.replace(spannable.getSpanEnd(span9) - 12, spannable.getSpanEnd(span9), "");
		}
		
		for (BackgroundColorSpan span10 : bgAccentPatterns) {
			spannable.replace(spannable.getSpanStart(span10), spannable.getSpanStart(span10) + 11, "");
			spannable.replace(spannable.getSpanEnd(span10) - 11, spannable.getSpanEnd(span10), "");
		}
		
		for (BackgroundColorSpan span11 : bgRedPatterns) {
			spannable.replace(spannable.getSpanStart(span11), spannable.getSpanStart(span11) + 8, "");
			spannable.replace(spannable.getSpanEnd(span11) - 8, spannable.getSpanEnd(span11), "");
		}
		
		for (CustomTypefaceSpan spanFont : fontPatterns) {
			spannable.replace(spannable.getSpanStart(spanFont), spannable.getSpanStart(spanFont) + 13, "");
			spannable.replace(spannable.getSpanEnd(spanFont) - 13, spannable.getSpanEnd(spanFont), "");
		} 
		
		for (AbsoluteSizeSpan spanSizeHuge : fontSizeHugePatterns) {
			spannable.replace(spannable.getSpanStart(spanSizeHuge), spannable.getSpanStart(spanSizeHuge) + 3, "");
			spannable.replace(spannable.getSpanEnd(spanSizeHuge) - 3, spannable.getSpanEnd(spanSizeHuge), "");
		} 
		
		for (AbsoluteSizeSpan spanSizeBig : fontSizeBigPatterns) {
			spannable.replace(spannable.getSpanStart(spanSizeBig), spannable.getSpanStart(spanSizeBig) + 3, "");
			spannable.replace(spannable.getSpanEnd(spanSizeBig) - 3, spannable.getSpanEnd(spanSizeBig), "");
		} 
		
		for (AbsoluteSizeSpan spanSizeMedium : fontSizeMediumPatterns) {
			spannable.replace(spannable.getSpanStart(spanSizeMedium), spannable.getSpanStart(spanSizeMedium) + 3, "");
			spannable.replace(spannable.getSpanEnd(spanSizeMedium) - 3, spannable.getSpanEnd(spanSizeMedium), "");
		} 
		
		for (AbsoluteSizeSpan spanSizeSmall : fontSizeSmallPatterns) {
			spannable.replace(spannable.getSpanStart(spanSizeSmall), spannable.getSpanStart(spanSizeSmall) + 3, "");
			spannable.replace(spannable.getSpanEnd(spanSizeSmall) - 3, spannable.getSpanEnd(spanSizeSmall), "");
		} 
		
		_textView.setText(spannable);
		_textView.setMovementMethod(LinkMovementMethod.getInstance());
	}
	
	
	public void _data_padane_wala_block() {
		String matchKey = getIntent().getStringExtra("key");
		
		if (matchKey != null && !matchKey.trim().equals("")) {
			
			All.orderByChild("key")
			.equalTo(matchKey.trim())
			.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						
						HashMap<String, Object> _childValue = new HashMap<>();
						
						for (DataSnapshot child : _data.getChildren()) {
							Object value = child.getValue();
							_childValue.put(child.getKey(), value == null ? "" : String.valueOf(value));
						}
						
						String joinFee = _childValue.containsKey("joinfee") ? String.valueOf(_childValue.get("joinfee")) : "";
						
						left = _childValue.containsKey("left") ? String.valueOf(_childValue.get("left")) : "";
						category1 = _childValue.containsKey("category") ? String.valueOf(_childValue.get("category")) : "";
						key1 = _childValue.containsKey("key") ? String.valueOf(_childValue.get("key")) : "";
						money3 = _childValue.containsKey("money3") ? String.valueOf(_childValue.get("money3")) : "";
						money4 = _childValue.containsKey("money4") ? String.valueOf(_childValue.get("money4")) : "";
						
						type.setText(_childValue.containsKey("type") ? String.valueOf(_childValue.get("type")) : "");
						Version.setText(_childValue.containsKey("version") ? String.valueOf(_childValue.get("version")) : "");
						Entry.setText(joinFee);
						time.setText(_childValue.containsKey("time") ? String.valueOf(_childValue.get("time")) : "");
						tittle.setText(_childValue.containsKey("name") ? String.valueOf(_childValue.get("name")) : "");
						mAP_.setText(_childValue.containsKey("map") ? String.valueOf(_childValue.get("map")) : "");
						
						// Image Load
						if (_data.hasChild("img")) {
							Glide.with(getApplicationContext())
							.load(Uri.parse(_data.child("img").getValue(String.class)))
							.into(banner);
						}
						
						if (joinFee.equals("0")) {
							MatchType.setText("Free");
						} else {
							MatchType.setText("Paid");
						}
						
						if ("ALREADY JOINED".equals(ALREADY_JOINED)) {
							textview57.setText("ALREADY JOINED");
						} else {
							if (left.equals("0")) {
								textview57.setText("MATCH FULL");
								
								linear134.setBackground(new GradientDrawable() {
									public GradientDrawable getIns(int a, int b) {
										this.setCornerRadius(a);
										this.setColor(b);
										return this;
									}
								}.getIns((int)0, 0xFF9E9E9E));
								
								textview57.setTextColor(0xFFFFFFFF);
							}
						}
						
						break;
					}
				}
				
				@Override
				public void onCancelled(DatabaseError _databaseError) {
				}
			});
		}
	}
	
	
	public void _play_data() {
		String matchKey = getIntent().getStringExtra("key");
		
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null
		&& currentUser.getEmail() != null
		&& matchKey != null
		&& !matchKey.trim().equals("")) {
			
			final String currentEmail = currentUser.getEmail().trim();
			
			all.orderByChild("match key")
			.equalTo(matchKey.trim())
			.addListenerForSingleValueEvent(new ValueEventListener() {
				
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					
					listmap.clear();
					personal_data.clear();
					
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						
						HashMap<String, Object> _childValue = new HashMap<>();
						
						for (DataSnapshot child : _data.getChildren()) {
							
							Object value = child.getValue();
							
							_childValue.put(
							child.getKey(),
							value == null ? "" : String.valueOf(value)
							);
						}
						
						// सभी players का पुराना data
						{
							HashMap<String, Object> _item = new HashMap<>();
							
							_item.put(
							"game name",
							_childValue.containsKey("game name")
							? _childValue.get("game name").toString()
							: ""
							);
							
							listmap.add(_item);
						}
						
						// Current user का email matching
						if (_childValue.containsKey("email")
						&& _childValue.get("email") != null
						&& _childValue.get("email")
						.toString()
						.trim()
						.equalsIgnoreCase(currentEmail)) {
							
							// Personal data भी पहले जैसा ही
							{
								HashMap<String, Object> _item = new HashMap<>();
								
								_item.put(
								"game name",
								_childValue.containsKey("game name")
								? _childValue.get("game name").toString()
								: ""
								);
								
								personal_data.add(_item);
							}
						}
					}
					
					// कोई भी player data उपलब्ध नहीं है
					if (listmap.size() == 0) {
						
						HashMap<String, Object> _item = new HashMap<>();
						
						_item.put(
						"game name",
						"Data is not available"
						);
						
						listmap.add(_item);
					}
					
					// Current user का email match नहीं हुआ
					if (personal_data.size() == 0) {
						
						HashMap<String, Object> _item = new HashMap<>();
						
						_item.put(
						"game name",
						"Not joined, please join first"
						);
						
						personal_data.add(_item);
					}
				}
				
				@Override
				public void onCancelled(DatabaseError _databaseError) {
					
				}
			});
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
			
			TextView2.setText("=> TEAM: ".concat(String.valueOf((long)(_position + 1)).concat(", POS: A- ")).concat(_data.get((int)_position).get("game name").toString()));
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
package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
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
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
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
import de.hdodenhof.circleimageview.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import android.content.pm.PackageManager;
import android.Manifest;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;

public class HomepageActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private FloatingActionButton _fab;
	private double count = 0;
	private double position = 0;
	private String pos = "";
	private double num = 0;
	private double n = 0;
	private double Earn_id = 0;
	private String email = "";
	private String key = "";
	private String pro = "";
	private String token = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String whatsapp = "";
	private String Instagram = "";
	private String WithdrawRequest = "";
	private String AddMoneyRequest = "";
	private String Taka_Add_Video = "";
	private double length = 0;
	private double n1 = 0;
	private String token_1 = "";
	private String sorry = "";
	
	private ArrayList<HashMap<String, Object>> images = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> Game_listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap2 = new ArrayList<>();
	
	private LinearLayout main_layout;
	private LinearLayout linear90;
	private LinearLayout main_multi_layout;
	private LinearLayout buttom_bar_layout;
	private CircleImageView circleimageview1;
	private TextView textview73;
	private ImageView imageview35;
	private LinearLayout linear92;
	private ImageView imageview36;
	private TextView cash1;
	private ScrollView Profile_layout;
	private LinearLayout ScrollView1;
	private LinearLayout LinearLayout122;
	private LinearLayout automatically_to_receive_category;
	private LinearLayout profile_access;
	private LinearLayout earning;
	private LinearLayout linear160;
	private ViewPager viewpager2;
	private LinearLayout LinearLayout97;
	private LinearLayout linear162;
	private ImageView Rakesh;
	private TextView announce_title;
	private LinearLayout linear179;
	private LinearLayout LinearLayout180;
	private TextView textview109;
	private LinearLayout option_linear;
	private TextView TextView104;
	private LinearLayout linear114;
	private LinearLayout linear241;
	private LinearLayout linear245;
	private LinearLayout linear249;
	private LinearLayout linear253;
	private ImageView ImageView86;
	private TextView TextView129;
	private TextView TextView128;
	private RecyclerView RecyclerView1;
	private LinearLayout button_options;
	private LinearLayout button_options2;
	private LinearLayout button_options3;
	private ImageView ImageView38;
	private LinearLayout LinearLayout98;
	private TextView TextView80;
	private ImageView imageview72;
	private LinearLayout linear95;
	private TextView textview116;
	private ImageView imageview73;
	private LinearLayout linear97;
	private TextView textview117;
	private LinearLayout C1;
	private LinearLayout c2;
	private LinearLayout c3;
	private ImageView imageview48;
	private TextView textview93;
	private ImageView imageview49;
	private TextView textview94;
	private ImageView imageview50;
	private TextView textview95;
	private LinearLayout c4;
	private LinearLayout c5;
	private LinearLayout c6;
	private ImageView imageview93;
	private TextView textview96;
	private ImageView imageview94;
	private TextView textview97;
	private ImageView imageview95;
	private TextView textview98;
	private LinearLayout c7;
	private LinearLayout c8;
	private LinearLayout c9;
	private ImageView imageview96;
	private TextView textview99;
	private ImageView imageview97;
	private TextView textview100;
	private ImageView imageview98;
	private TextView textview101;
	private LinearLayout c10;
	private LinearLayout c11;
	private LinearLayout c12;
	private ImageView imageview99;
	private TextView textview102;
	private ImageView imageview100;
	private TextView textview103;
	private ImageView imageview101;
	private TextView textview104;
	private LinearLayout c13;
	private LinearLayout c14;
	private LinearLayout c15;
	private ImageView imageview102;
	private TextView textview105;
	private ImageView imageview103;
	private TextView textview106;
	private ImageView imageview104;
	private TextView textview107;
	private LinearLayout LinearLayout164;
	private TextView username;
	private LinearLayout LinearLayout158;
	private LinearLayout l1;
	private LinearLayout l2;
	private LinearLayout l3;
	private LinearLayout LinearLayout157;
	private LinearLayout l4;
	private LinearLayout l5;
	private LinearLayout l6;
	private LinearLayout l11;
	private LinearLayout linear99;
	private LinearLayout l9;
	private LinearLayout l10;
	private LinearLayout linear104;
	private LinearLayout l12;
	private TextView TextView108;
	private TextView TextView125;
	private CircleImageView CircleImageView2;
	private LinearLayout linear49;
	private LinearLayout linear52;
	private LinearLayout linear53;
	private LinearLayout linear54;
	private LinearLayout linear55;
	private LinearLayout linear56;
	private TextView mchplayed;
	private TextView textview48;
	private TextView total_kills;
	private TextView textview50;
	private LinearLayout LinearLayout183;
	private TextView textview52;
	private ImageView ImageView79;
	private TextView amount_won;
	private ImageView img1;
	private TextView textview53;
	private LinearLayout linear57;
	private ImageView imageview38;
	private ImageView img2;
	private TextView textview54;
	private LinearLayout linear59;
	private ImageView imageview67;
	private ImageView img3;
	private TextView textview55;
	private LinearLayout linear61;
	private ImageView imageview7;
	private ImageView ImageView78;
	private TextView TextView106;
	private LinearLayout linear178;
	private ImageView ImageView58;
	private ImageView img4;
	private TextView textview56;
	private LinearLayout linear63;
	private ImageView imageview9;
	private ImageView img5;
	private TextView textview57;
	private LinearLayout linear65;
	private ImageView imageview11;
	private ImageView img6;
	private TextView textview58;
	private LinearLayout linear67;
	private ImageView imageview13;
	private ImageView img11;
	private TextView textview119;
	private LinearLayout linear254;
	private Switch Switch1;
	private ImageView imageview26;
	private TextView textview65;
	private LinearLayout linear100;
	private ImageView imageview27;
	private ImageView img9;
	private TextView textview61;
	private LinearLayout linear73;
	private ImageView imageview19;
	private ImageView img10;
	private TextView textview62;
	private LinearLayout linear75;
	private ImageView imageview21;
	private ImageView imageview32;
	private TextView textview68;
	private LinearLayout linear105;
	private ImageView imageview33;
	private ImageView img12;
	private TextView textview64;
	private LinearLayout linear79;
	private ImageView imageview25;
	private LinearLayout ScrollView2;
	private LinearLayout linear102;
	private CardView CardView1;
	private CardView CardView2;
	private LinearLayout linear108;
	private ImageView ImageView84;
	private ImageView ImageView87;
	private CardView CardView3;
	private ImageView ImageView88;
	private LinearLayout linear1;
	private LinearLayout linear3;
	private LinearLayout linear5;
	private ImageView imageview1;
	private TextView textview1;
	private ImageView imageview3;
	private TextView textview3;
	private ImageView imageview5;
	private TextView textview5;
	
	private Intent intent = new Intent();
	private TimerTask t;
	private AlertDialog.Builder d1;
	private SharedPreferences temp;
	private SharedPreferences sp;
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
	private DatabaseReference Game = _firebase.getReference("Category");
	private ChildEventListener _Game_child_listener;
	private DatabaseReference slider = _firebase.getReference("slider");
	private ChildEventListener _slider_child_listener;
	private Intent category = new Intent();
	private TimerTask tt;
	private Intent i = new Intent();
	private Intent i2 = new Intent();
	private DatabaseReference Updates = _firebase.getReference("Updates");
	private ChildEventListener _Updates_child_listener;
	private Intent web = new Intent();
	private DatabaseReference personal = _firebase.getReference("personal");
	private ChildEventListener _personal_child_listener;
	private RequestNetwork requestNetwork;
	private RequestNetwork.RequestListener _requestNetwork_request_listener;
	private RequestNetwork No_internet_connection;
	private RequestNetwork.RequestListener _No_internet_connection_request_listener;
	private TimerTask yop;
	private TimerTask tq;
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
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.homepage);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_fab = findViewById(R.id._fab);
		main_layout = findViewById(R.id.main_layout);
		linear90 = findViewById(R.id.linear90);
		main_multi_layout = findViewById(R.id.main_multi_layout);
		buttom_bar_layout = findViewById(R.id.buttom_bar_layout);
		circleimageview1 = findViewById(R.id.circleimageview1);
		textview73 = findViewById(R.id.textview73);
		imageview35 = findViewById(R.id.imageview35);
		linear92 = findViewById(R.id.linear92);
		imageview36 = findViewById(R.id.imageview36);
		cash1 = findViewById(R.id.cash1);
		Profile_layout = findViewById(R.id.Profile_layout);
		ScrollView1 = findViewById(R.id.ScrollView1);
		LinearLayout122 = findViewById(R.id.LinearLayout122);
		automatically_to_receive_category = findViewById(R.id.automatically_to_receive_category);
		profile_access = findViewById(R.id.profile_access);
		earning = findViewById(R.id.earning);
		linear160 = findViewById(R.id.linear160);
		viewpager2 = findViewById(R.id.viewpager2);
		LinearLayout97 = findViewById(R.id.LinearLayout97);
		linear162 = findViewById(R.id.linear162);
		Rakesh = findViewById(R.id.Rakesh);
		announce_title = findViewById(R.id.announce_title);
		linear179 = findViewById(R.id.linear179);
		LinearLayout180 = findViewById(R.id.LinearLayout180);
		textview109 = findViewById(R.id.textview109);
		option_linear = findViewById(R.id.option_linear);
		TextView104 = findViewById(R.id.TextView104);
		linear114 = findViewById(R.id.linear114);
		linear241 = findViewById(R.id.linear241);
		linear245 = findViewById(R.id.linear245);
		linear249 = findViewById(R.id.linear249);
		linear253 = findViewById(R.id.linear253);
		ImageView86 = findViewById(R.id.ImageView86);
		TextView129 = findViewById(R.id.TextView129);
		TextView128 = findViewById(R.id.TextView128);
		RecyclerView1 = findViewById(R.id.RecyclerView1);
		button_options = findViewById(R.id.button_options);
		button_options2 = findViewById(R.id.button_options2);
		button_options3 = findViewById(R.id.button_options3);
		ImageView38 = findViewById(R.id.ImageView38);
		LinearLayout98 = findViewById(R.id.LinearLayout98);
		TextView80 = findViewById(R.id.TextView80);
		imageview72 = findViewById(R.id.imageview72);
		linear95 = findViewById(R.id.linear95);
		textview116 = findViewById(R.id.textview116);
		imageview73 = findViewById(R.id.imageview73);
		linear97 = findViewById(R.id.linear97);
		textview117 = findViewById(R.id.textview117);
		C1 = findViewById(R.id.C1);
		c2 = findViewById(R.id.c2);
		c3 = findViewById(R.id.c3);
		imageview48 = findViewById(R.id.imageview48);
		textview93 = findViewById(R.id.textview93);
		imageview49 = findViewById(R.id.imageview49);
		textview94 = findViewById(R.id.textview94);
		imageview50 = findViewById(R.id.imageview50);
		textview95 = findViewById(R.id.textview95);
		c4 = findViewById(R.id.c4);
		c5 = findViewById(R.id.c5);
		c6 = findViewById(R.id.c6);
		imageview93 = findViewById(R.id.imageview93);
		textview96 = findViewById(R.id.textview96);
		imageview94 = findViewById(R.id.imageview94);
		textview97 = findViewById(R.id.textview97);
		imageview95 = findViewById(R.id.imageview95);
		textview98 = findViewById(R.id.textview98);
		c7 = findViewById(R.id.c7);
		c8 = findViewById(R.id.c8);
		c9 = findViewById(R.id.c9);
		imageview96 = findViewById(R.id.imageview96);
		textview99 = findViewById(R.id.textview99);
		imageview97 = findViewById(R.id.imageview97);
		textview100 = findViewById(R.id.textview100);
		imageview98 = findViewById(R.id.imageview98);
		textview101 = findViewById(R.id.textview101);
		c10 = findViewById(R.id.c10);
		c11 = findViewById(R.id.c11);
		c12 = findViewById(R.id.c12);
		imageview99 = findViewById(R.id.imageview99);
		textview102 = findViewById(R.id.textview102);
		imageview100 = findViewById(R.id.imageview100);
		textview103 = findViewById(R.id.textview103);
		imageview101 = findViewById(R.id.imageview101);
		textview104 = findViewById(R.id.textview104);
		c13 = findViewById(R.id.c13);
		c14 = findViewById(R.id.c14);
		c15 = findViewById(R.id.c15);
		imageview102 = findViewById(R.id.imageview102);
		textview105 = findViewById(R.id.textview105);
		imageview103 = findViewById(R.id.imageview103);
		textview106 = findViewById(R.id.textview106);
		imageview104 = findViewById(R.id.imageview104);
		textview107 = findViewById(R.id.textview107);
		LinearLayout164 = findViewById(R.id.LinearLayout164);
		username = findViewById(R.id.username);
		LinearLayout158 = findViewById(R.id.LinearLayout158);
		l1 = findViewById(R.id.l1);
		l2 = findViewById(R.id.l2);
		l3 = findViewById(R.id.l3);
		LinearLayout157 = findViewById(R.id.LinearLayout157);
		l4 = findViewById(R.id.l4);
		l5 = findViewById(R.id.l5);
		l6 = findViewById(R.id.l6);
		l11 = findViewById(R.id.l11);
		linear99 = findViewById(R.id.linear99);
		l9 = findViewById(R.id.l9);
		l10 = findViewById(R.id.l10);
		linear104 = findViewById(R.id.linear104);
		l12 = findViewById(R.id.l12);
		TextView108 = findViewById(R.id.TextView108);
		TextView125 = findViewById(R.id.TextView125);
		CircleImageView2 = findViewById(R.id.CircleImageView2);
		linear49 = findViewById(R.id.linear49);
		linear52 = findViewById(R.id.linear52);
		linear53 = findViewById(R.id.linear53);
		linear54 = findViewById(R.id.linear54);
		linear55 = findViewById(R.id.linear55);
		linear56 = findViewById(R.id.linear56);
		mchplayed = findViewById(R.id.mchplayed);
		textview48 = findViewById(R.id.textview48);
		total_kills = findViewById(R.id.total_kills);
		textview50 = findViewById(R.id.textview50);
		LinearLayout183 = findViewById(R.id.LinearLayout183);
		textview52 = findViewById(R.id.textview52);
		ImageView79 = findViewById(R.id.ImageView79);
		amount_won = findViewById(R.id.amount_won);
		img1 = findViewById(R.id.img1);
		textview53 = findViewById(R.id.textview53);
		linear57 = findViewById(R.id.linear57);
		imageview38 = findViewById(R.id.imageview38);
		img2 = findViewById(R.id.img2);
		textview54 = findViewById(R.id.textview54);
		linear59 = findViewById(R.id.linear59);
		imageview67 = findViewById(R.id.imageview67);
		img3 = findViewById(R.id.img3);
		textview55 = findViewById(R.id.textview55);
		linear61 = findViewById(R.id.linear61);
		imageview7 = findViewById(R.id.imageview7);
		ImageView78 = findViewById(R.id.ImageView78);
		TextView106 = findViewById(R.id.TextView106);
		linear178 = findViewById(R.id.linear178);
		ImageView58 = findViewById(R.id.ImageView58);
		img4 = findViewById(R.id.img4);
		textview56 = findViewById(R.id.textview56);
		linear63 = findViewById(R.id.linear63);
		imageview9 = findViewById(R.id.imageview9);
		img5 = findViewById(R.id.img5);
		textview57 = findViewById(R.id.textview57);
		linear65 = findViewById(R.id.linear65);
		imageview11 = findViewById(R.id.imageview11);
		img6 = findViewById(R.id.img6);
		textview58 = findViewById(R.id.textview58);
		linear67 = findViewById(R.id.linear67);
		imageview13 = findViewById(R.id.imageview13);
		img11 = findViewById(R.id.img11);
		textview119 = findViewById(R.id.textview119);
		linear254 = findViewById(R.id.linear254);
		Switch1 = findViewById(R.id.Switch1);
		imageview26 = findViewById(R.id.imageview26);
		textview65 = findViewById(R.id.textview65);
		linear100 = findViewById(R.id.linear100);
		imageview27 = findViewById(R.id.imageview27);
		img9 = findViewById(R.id.img9);
		textview61 = findViewById(R.id.textview61);
		linear73 = findViewById(R.id.linear73);
		imageview19 = findViewById(R.id.imageview19);
		img10 = findViewById(R.id.img10);
		textview62 = findViewById(R.id.textview62);
		linear75 = findViewById(R.id.linear75);
		imageview21 = findViewById(R.id.imageview21);
		imageview32 = findViewById(R.id.imageview32);
		textview68 = findViewById(R.id.textview68);
		linear105 = findViewById(R.id.linear105);
		imageview33 = findViewById(R.id.imageview33);
		img12 = findViewById(R.id.img12);
		textview64 = findViewById(R.id.textview64);
		linear79 = findViewById(R.id.linear79);
		imageview25 = findViewById(R.id.imageview25);
		ScrollView2 = findViewById(R.id.ScrollView2);
		linear102 = findViewById(R.id.linear102);
		CardView1 = findViewById(R.id.CardView1);
		CardView2 = findViewById(R.id.CardView2);
		linear108 = findViewById(R.id.linear108);
		ImageView84 = findViewById(R.id.ImageView84);
		ImageView87 = findViewById(R.id.ImageView87);
		CardView3 = findViewById(R.id.CardView3);
		ImageView88 = findViewById(R.id.ImageView88);
		linear1 = findViewById(R.id.linear1);
		linear3 = findViewById(R.id.linear3);
		linear5 = findViewById(R.id.linear5);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		imageview3 = findViewById(R.id.imageview3);
		textview3 = findViewById(R.id.textview3);
		imageview5 = findViewById(R.id.imageview5);
		textview5 = findViewById(R.id.textview5);
		d1 = new AlertDialog.Builder(this);
		temp = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		sp = getSharedPreferences("sp", Activity.MODE_PRIVATE);
		fauth = FirebaseAuth.getInstance();
		requestNetwork = new RequestNetwork(this);
		No_internet_connection = new RequestNetwork(this);
		Auth = FirebaseAuth.getInstance();
		
		imageview35.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), NotificationActivity.class);
				startActivity(intent);
			}
		});
		
		linear92.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), MyWalletActivity.class);
				startActivity(intent);
			}
		});
		
		viewpager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
			@Override
			public void onPageScrolled(int _position, float _positionOffset, int _positionOffsetPixels) {
				
			}
			
			@Override
			public void onPageSelected(int _position) {
				position = _position;
				count = _position;
				RecyclerView1.setAdapter(new RecyclerView1Adapter(listmap));
				RecyclerView1.smoothScrollToPosition((int)_position);
			}
			
			@Override
			public void onPageScrollStateChanged(int _scrollState) {
				
			}
		});
		
		linear162.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), NotificationActivity.class);
				startActivity(intent);
			}
		});
		
		button_options.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), MyMatchesActivity.class);
				intent.putExtra("status", "start");
				intent.putExtra("category", "all");
				intent.putExtra("My Matches ", "Ongoing");
				startActivity(intent);
			}
		});
		
		button_options2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), MyMatchesActivity.class);
				intent.putExtra("status", "pending");
				intent.putExtra("category", "all");
				intent.putExtra("My Matches ", "Upcoming ");
				startActivity(intent);
			}
		});
		
		button_options3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), MyMatchesActivity.class);
				intent.putExtra("status", "done");
				intent.putExtra("category", "all");
				intent.putExtra("My Matches ", "Completed");
				startActivity(intent);
			}
		});
		
		C1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview93.getText().toString());
				startActivity(category);
			}
		});
		
		c2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview94.getText().toString());
				startActivity(category);
			}
		});
		
		c3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview95.getText().toString());
				startActivity(category);
			}
		});
		
		c4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview96.getText().toString());
				startActivity(category);
			}
		});
		
		c5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview97.getText().toString());
				startActivity(category);
			}
		});
		
		c6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview98.getText().toString());
				startActivity(category);
			}
		});
		
		c7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview99.getText().toString());
				startActivity(category);
			}
		});
		
		c8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview100.getText().toString());
				startActivity(category);
			}
		});
		
		c9.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview101.getText().toString());
				startActivity(category);
			}
		});
		
		c10.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview102.getText().toString());
				startActivity(category);
			}
		});
		
		c11.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview103.getText().toString());
				startActivity(category);
			}
		});
		
		c12.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview104.getText().toString());
				startActivity(category);
			}
		});
		
		c13.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview105.getText().toString());
				startActivity(category);
			}
		});
		
		c14.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview106.getText().toString());
				startActivity(category);
			}
		});
		
		c15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				category.setClass(getApplicationContext(), MatchesActivity.class);
				category.putExtra("category", textview107.getText().toString());
				startActivity(category);
			}
		});
		
		l1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l1);
				intent.setClass(getApplicationContext(), EditProfActivity.class);
				startActivity(intent);
			}
		});
		
		l2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l2);
				intent.setClass(getApplicationContext(), MyWalletActivity.class);
				startActivity(intent);
			}
		});
		
		l3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l3);
				intent.setClass(getApplicationContext(), MyTournamentsActivity.class);
				startActivity(intent);
			}
		});
		
		LinearLayout157.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(LinearLayout157);
				intent.setClass(getApplicationContext(), LeaderboardActivity.class);
				startActivity(intent);
			}
		});
		
		l4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l4);
				intent.setClass(getApplicationContext(), NotificationActivity.class);
				startActivity(intent);
			}
		});
		
		l6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l5);
				intent.setClass(getApplicationContext(), CustSupportActivity.class);
				startActivity(intent);
			}
		});
		
		linear99.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(linear99);
				intent.setClass(getApplicationContext(), RefundPoliActivity.class);
				startActivity(intent);
			}
		});
		
		l9.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l9);
				intent.setClass(getApplicationContext(), AboutUsActivity.class);
				startActivity(intent);
			}
		});
		
		l10.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l10);
				intent.setClass(getApplicationContext(), PrivacyPolicyActivity.class);
				startActivity(intent);
			}
		});
		
		linear104.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(linear104);
				intent.setClass(getApplicationContext(), TermsConditionsActivity.class);
				startActivity(intent);
			}
		});
		
		l12.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(l12);
				d1.setTitle("Confirmation");
				d1.setMessage("Are you sure logout from current account ? ");
				d1.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						temp.edit().remove("uid").commit();
						FirebaseAuth.getInstance().signOut();
						i.setClass(getApplicationContext(), Login1Activity.class);
						startActivity(i);
						finish();
					}
				});
				d1.setNegativeButton("No", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				d1.create().show();
			}
		});
		
		Switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				if (_isChecked) {
					if (TextView125.getText().toString().equals("")) {
						
					} else {
						if (!TextView125.getText().toString().equals("")) {
							try {
								if (email.equals("bbrasrjkwsji@gmail.com") || email.equals("kumaradesh2002@gmail.com")) {
									
								}
							} catch (Exception e) {
								
							}
						}
					}
				} else {
					map = new HashMap<>();
					map.put("fcm", "no");
					map.put("fcm token", TextView125.getText().toString());
					map.clear();
				}
			}
		});
		
		CardView1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), EnterReferActivity.class);
				startActivity(intent);
			}
		});
		
		CardView2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), LuckyDrawActivity.class);
				startActivity(intent);
			}
		});
		
		CardView3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), RedeemListActivity.class);
				startActivity(intent);
			}
		});
		
		linear1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_fab.hide();
				automatically_to_receive_category.setVisibility(View.GONE);
				profile_access.setVisibility(View.GONE);
				earning.setVisibility(View.VISIBLE);
				textview1.setTextColor(0xFFFFFFFF);
				imageview1.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
				textview3.setTextColor(0xFF607D8B);
				imageview3.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				textview5.setTextColor(0xFF607D8B);
				imageview5.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				_clickeffect(linear1);
				_colorTransform(imageview1, "#FFFFFF");
				_colorTransform(imageview5, "#FF607D8B");
			}
		});
		
		linear3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_fab.show();
				automatically_to_receive_category.setVisibility(View.VISIBLE);
				profile_access.setVisibility(View.GONE);
				earning.setVisibility(View.GONE);
				textview1.setTextColor(0xFF607D8B);
				imageview1.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				textview3.setTextColor(0xFFFFFFFF);
				imageview3.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
				textview5.setTextColor(0xFF607D8B);
				imageview5.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				_clickeffect(linear3);
				_colorTransform(imageview1, "#FF607D8B");
				_colorTransform(imageview5, "#FF607D8B");
				if (SketchwareUtil.isConnected(getApplicationContext())) {
					
					if (sorry.contains("sorry")) {
						sorry = "false";
						
						if (listmap == null) {
							listmap = new ArrayList<>();
						}
						
						if (listmap.size() == 0) {
							HashMap<String, Object> item1 = new HashMap<>();
							item1.put("a", "b");
							listmap.add(item1);
							
							HashMap<String, Object> item2 = new HashMap<>();
							item2.put("c", "d");
							listmap.add(item2);
							
							HashMap<String, Object> item3 = new HashMap<>();
							item3.put("e", "f");
							listmap.add(item3);
							
							HashMap<String, Object> item4 = new HashMap<>();
							item4.put("g", "h");
							listmap.add(item4);
							
							HashMap<String, Object> item5 = new HashMap<>();
							item5.put("i", "j");
							listmap.add(item5);
						}
						
						position = 0;
						count = 0;
						
						if (RecyclerView1.getAdapter() != null) {
							RecyclerView1.getAdapter().notifyDataSetChanged();
						}
						
						if (viewpager2.getAdapter() != null) {
							viewpager2.getAdapter().notifyDataSetChanged();
						}
						
						if (t != null) {
							t.cancel();
						}
						
						t = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										if (listmap != null && listmap.size() > 0 && viewpager2.getAdapter() != null) {
											viewpager2.setCurrentItem((int) count, true);
											count++;
											
											if (count >= listmap.size()) {
												count = 0;
											}
										}
									}
								});
							}
						};
						
						_timer.scheduleAtFixedRate(t, 0, 3000);
					}
				}
			}
		});
		
		linear5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_fab.hide();
				automatically_to_receive_category.setVisibility(View.GONE);
				profile_access.setVisibility(View.VISIBLE);
				earning.setVisibility(View.GONE);
				textview1.setTextColor(0xFF607D8B);
				imageview1.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				textview3.setTextColor(0xFF607D8B);
				imageview3.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
				textview5.setTextColor(0xFFFFFFFF);
				imageview5.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
				_clickeffect(linear5);
				_colorTransform(imageview5, "#FFFFFF");
				_colorTransform(imageview1, "#FF607D8B");
			}
		});
		
		_fab.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				try {
					i.setAction(Intent.ACTION_VIEW);
					i.setData(Uri.parse(whatsapp));
					startActivity(i);
				} catch (Exception e) {
					
				}
			}
		});
		
		_Game_child_listener = new ChildEventListener() {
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
		Game.addChildEventListener(_Game_child_listener);
		
		_slider_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals("text slider")) {
					
					final ArrayList<String> texts = new ArrayList<>();
					
					for (int i = 0; i <= 3; i++) {
						String key = (i == 0) ? "text slider" : "text slider" + i;
						
						if (_childValue.containsKey(key)) {
							texts.add(_childValue.get(key).toString());
						}
					}
					
					if (texts.size() > 0) {
						
						if (tq != null) {
							tq.cancel();
						}
						
						final int[] index = {0};
						
						tq = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										announce_title.setText(texts.get(index[0]));
										
										index[0]++;
										if (index[0] >= texts.size()) {
											index[0] = 0;
										}
									}
								});
							}
						};
						
						_timer.scheduleAtFixedRate(tq, 0, 4000);
					}
				}
				
				
				if (_childKey.equals("slider")) {
					
					SharedPreferences.Editor editor = sp.edit();
					
					for (int i = 1; i <= 5; i++) {
						
						if (_childValue.containsKey("image" + i)) {
							editor.putString("img" + i, _childValue.get("image" + i).toString());
						}
						
						if (_childValue.containsKey("link" + i)) {
							editor.putString("link" + i, _childValue.get("link" + i).toString());
						}
					}
					
					editor.apply();
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals("text slider")) {
					
					final ArrayList<String> texts = new ArrayList<>();
					
					for (int i = 0; i <= 3; i++) {
						String key = (i == 0) ? "text slider" : "text slider" + i;
						
						if (_childValue.containsKey(key)) {
							texts.add(_childValue.get(key).toString());
						}
					}
					
					if (texts.size() > 0) {
						
						if (tq != null) {
							tq.cancel();
						}
						
						final int[] index = {0};
						
						tq = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										announce_title.setText(texts.get(index[0]));
										
										index[0]++;
										if (index[0] >= texts.size()) {
											index[0] = 0;
										}
									}
								});
							}
						};
						
						_timer.scheduleAtFixedRate(tq, 0, 4000);
					}
				}
				
				
				if (_childKey.equals("slider")) {
					
					SharedPreferences.Editor editor = sp.edit();
					
					for (int i = 1; i <= 5; i++) {
						
						if (_childValue.containsKey("image" + i)) {
							editor.putString("img" + i, _childValue.get("image" + i).toString());
						}
						
						if (_childValue.containsKey("link" + i)) {
							editor.putString("link" + i, _childValue.get("link" + i).toString());
						}
					}
					
					editor.apply();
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
		slider.addChildEventListener(_slider_child_listener);
		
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
		
		_personal_child_listener = new ChildEventListener() {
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
		personal.addChildEventListener(_personal_child_listener);
		
		_requestNetwork_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_No_internet_connection_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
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
		requestNetwork.startRequestNetwork(RequestNetworkController.GET, "https://www.google.com", "", _requestNetwork_request_listener);
		_data();
		if (listmap == null) {
			listmap = new ArrayList<>();
		}
		
		key = temp.getString("uid", "");
		
		viewpager2.setAdapter(new Viewpager2Adapter(listmap));
		
		RecyclerView1.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
		RecyclerView1.setHasFixedSize(true);
		RecyclerView1.setAdapter(new RecyclerView1Adapter(listmap));
		
		if (SketchwareUtil.isConnected(getApplicationContext())) {
			sorry = "false";
			_category_colour();
			
			profile_access.setVisibility(View.GONE);
			automatically_to_receive_category.setVisibility(View.VISIBLE);
			earning.setVisibility(View.GONE);
			
			TextView128.setVisibility(View.GONE);
			TextView129.setVisibility(View.GONE);
			ImageView86.setVisibility(View.GONE);
			
			if (listmap.size() == 0) {
				HashMap<String, Object> item1 = new HashMap<>();
				item1.put("a", "b");
				listmap.add(item1);
				
				HashMap<String, Object> item2 = new HashMap<>();
				item2.put("c", "d");
				listmap.add(item2);
				
				HashMap<String, Object> item3 = new HashMap<>();
				item3.put("e", "f");
				listmap.add(item3);
				
				HashMap<String, Object> item4 = new HashMap<>();
				item4.put("g", "h");
				listmap.add(item4);
				
				HashMap<String, Object> item5 = new HashMap<>();
				item5.put("i", "j");
				listmap.add(item5);
			}
			
			if (viewpager2.getAdapter() != null) {
				viewpager2.getAdapter().notifyDataSetChanged();
			}
			
			if (RecyclerView1.getAdapter() != null) {
				RecyclerView1.getAdapter().notifyDataSetChanged();
			}
			
			TextView125.setVisibility(View.GONE);
			_ui_list_design_ongoing();
			_ui_design();
			_ProfileUi();
			_change();
			_game_engine_height_show();
			_device_token_generated_game_address_India_server_PHP();
			_target_colour_SDK_Android_13();
			_PowerfulDisplayMatrix();
			_tttff(Rakesh);
			
			position = 0;
			count = 0;
			
			if (t != null) {
				t.cancel();
			}
			
			t = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							if (listmap != null && listmap.size() > 0 && viewpager2.getAdapter() != null) {
								viewpager2.setCurrentItem((int) count, true);
								count++;
								
								if (count >= listmap.size()) {
									count = 0;
								}
							}
						}
					});
				}
			};
			_timer.scheduleAtFixedRate(t, 0, 3000);
			
			textview1.setTextColor(0xFF607D8B);
			imageview1.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
			textview3.setTextColor(0xFFFFFFFF);
			imageview3.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
			textview5.setTextColor(0xFF607D8B);
			imageview5.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
			_colorTransform(imageview1, "#FF607D8B");
			_colorTransform(imageview5, "#FF607D8B");
			
		} else {
			sorry = "sorry";
			
			if (yop != null) {
				yop.cancel();
			}
			
			yop = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							SketchwareUtil.showMessage(getApplicationContext(), "No internet connection");
						}
					});
				}
			};
			_timer.scheduleAtFixedRate(yop, 0, 15000);
			
			profile_access.setVisibility(View.GONE);
			automatically_to_receive_category.setVisibility(View.VISIBLE);
			earning.setVisibility(View.GONE);
			_category_colour();
			
			TextView128.setVisibility(View.GONE);
			TextView129.setVisibility(View.GONE);
			ImageView86.setVisibility(View.GONE);
			
			viewpager2.setAdapter(new Viewpager2Adapter(listmap));
			
			TextView125.setVisibility(View.GONE);
			_ui_list_design_ongoing();
			_ui_design();
			_ProfileUi();
			_change();
			_game_engine_height_show();
			_device_token_generated_game_address_India_server_PHP();
			_target_colour_SDK_Android_13();
			_PowerfulDisplayMatrix();
			_tttff(Rakesh);
			
			textview1.setTextColor(0xFF607D8B);
			imageview1.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
			textview3.setTextColor(0xFFFFFFFF);
			imageview3.setColorFilter(0xFFFFFFFF, PorterDuff.Mode.MULTIPLY);
			textview5.setTextColor(0xFF607D8B);
			imageview5.setColorFilter(0xFF607D8B, PorterDuff.Mode.MULTIPLY);
			_colorTransform(imageview1, "#FF607D8B");
			_colorTransform(imageview5, "#FF607D8B");
		}
	}
	
	@Override
	public void onBackPressed() {
		SketchwareUtil.showMessage(getApplicationContext(), "Please click BACK again to exit");
	}
	
	
	@Override
	public void onResume() {
		super.onResume();
		_check_out_user_data();
	}
	public void _ui_list_design_ongoing() {
		button_options.setElevation((float)8);
		button_options2.setElevation((float)8);
		button_options3.setElevation((float)8);
		button_options.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFFFFFFFF, 0xFFFFFFFF));
		button_options2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFFFFFFFF, 0xFFFFFFFF));
		button_options3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFFFFFFFF, 0xFFFFFFFF));
	}
	
	
	public void _ui_design() {
		linear92.setElevation((float)8);
		linear92.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
	}
	
	
	public void _ProfileUi() {
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l1);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l2);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l3);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l4);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l5);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l6);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l11);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l9);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l10);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, l12);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, linear99);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, linear104);
		_shape(10, 10, 10, 10, "#ffffff", "#ffffff", 0, LinearLayout157);
		_shape(20, 20, 20, 20, "#ffffff", "#ffffff", 0, linear49);
		linear49.setElevation(10);
		l1.setElevation((float)10);
		l2.setElevation((float)10);
		l3.setElevation((float)10);
		l4.setElevation((float)10);
		l5.setElevation((float)10);
		l6.setElevation((float)10);
		l11.setElevation((float)10);
		l9.setElevation((float)10);
		l10.setElevation((float)10);
		l12.setElevation((float)10);
		linear99.setElevation((float)10);
		linear104.setElevation((float)10);
		LinearLayout157.setElevation((float)10);
		linear92.setElevation((float)8);
		viewpager2.setElevation((float)5);
		img1.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img4.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img9.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img10.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img12.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img3.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		imageview32.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
		img11.setColorFilter(0xFF3D9CC1, PorterDuff.Mode.MULTIPLY);
	}
	
	
	public void _change() {
		
	}
	
	
	public void _notification(final String _Title, final String _Content) {
		final Context context = getApplicationContext();
		
		
		NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
		
		Intent intent = new Intent(this, HomepageActivity.class); 
		intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP); 
		PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, 0); 
		androidx.core.app.NotificationCompat.Builder builder; 
		int notificationId = 1;
		String channelId = "channel-01";
		String channelName = "Channel Name";
		int importance = NotificationManager.IMPORTANCE_HIGH;
		
		if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
			NotificationChannel mChannel = new NotificationChannel(
			channelId, channelName, importance);
			notificationManager.createNotificationChannel(mChannel);
		}
		androidx.core.app.NotificationCompat.Builder mBuilder = new androidx.core.app.NotificationCompat.Builder(context, channelId)
		.setSmallIcon(R.drawable.announcement)
		.setContentTitle(_Title)
		.setContentText(_Content)
		.setAutoCancel(true)
		.setOngoing(false)
		.setContentIntent(pendingIntent);
		TaskStackBuilder stackBuilder = TaskStackBuilder.create(context);
		stackBuilder.addNextIntent(intent);
		PendingIntent resultPendingIntent = stackBuilder.getPendingIntent(
		0,
		PendingIntent.FLAG_UPDATE_CURRENT
		);
		mBuilder.setContentIntent(resultPendingIntent);
		
		notificationManager.notify(notificationId, mBuilder.build());
	}
	
	
	public void _argnotification(final String _title, final String _message) {
		Notification.Builder mBuilder = new Notification.Builder(HomepageActivity.this);
		mBuilder.setSmallIcon(R.drawable.announcement_b);
		mBuilder.setContentTitle(_title);
		mBuilder.setContentText(_message);
		mBuilder.setDefaults( Notification.DEFAULT_SOUND | Notification.DEFAULT_VIBRATE);
		NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
		int crk = 1;
		notificationManager.notify(crk, mBuilder.build());
	}
	
	
	public void _GradientRound(final View _view, final String _color1, final String _color2, final double _round) {
		int[] colors = { Color.parseColor(_color1), Color.parseColor(_color2) }; android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.RIGHT_LEFT, colors); gd.setCornerRadius((int)_round); _view.setBackground(gd);
	}
	
	
	public void _clickeffect(final View _view) {
		
	}
	
	
	public void _tbui(final View _view) {
		// drawable banate waqt (logo lagane ke liye)
		android.graphics.drawable.Drawable CRNHI = 
		_view.getResources().getDrawable(R.drawable.file_000000006c4062089bd9b7efce4b16b2); // <-- yahan tumhara logo file crj.png hai
		
		// convert 5dp to pixels
		float radius = TypedValue.applyDimension(
		TypedValue.COMPLEX_UNIT_DIP,
		5,
		_view.getResources().getDisplayMetrics()
		);
		
		// Rounded background ke liye shape banate hain
		android.graphics.drawable.GradientDrawable shape = new android.graphics.drawable.GradientDrawable();
		shape.setCornerRadii(new float[]{
			radius, radius,   // top-left
			radius, radius,   // top-right
			0, 0,             // bottom-right
			0, 0              // bottom-left
		});
		shape.setStroke(0, Color.parseColor("#000000"));
		
		// Drawable layer banate hain jisme logo + round shape dono honge
		android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(
		new android.graphics.drawable.Drawable[]{CRNHI, shape}
		);
		
		// Background set karo
		_view.setBackground(layerDrawable);
		
		// IMPORTANT: enable clipping to outline (API 21+)
		if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
			_view.setClipToOutline(true);
		}
	}
	
	
	public void _game_engine_height_show() {
		
	}
	
	
	public void _EarnList() {
		
	}
	
	
	public void _device_token_generated_game_address_India_server_PHP() {
		
	}
	
	
	public void _DOM() {
		
	}
	
	
	public void _target_colour_SDK_Android_13() {
		CardView1.setRadius((float)25);
		CardView2.setRadius((float)25);
		CardView3.setRadius((float)25);
		CardView1.setElevation((float)8);
		CardView2.setElevation((float)8);
		CardView3.setElevation((float)8);
	}
	
	
	public void _tttff(final View _view) {
		
	}
	
	
	public void _game_online_user_all() {
		
	}
	
	
	public void _PowerfulDisplayMatrix() {
		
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
	
	
	public void _check_block_add() {
		try {
			java.net.InetAddress ip = java.net.InetAddress.getByName("googleads.g.doubleclick.net");
			if (ip == null || ip.getHostAddress().equals("")) {
				
				new android.app.AlertDialog.Builder(this)
				.setTitle("Ad Block Detected 🚫")
				.setMessage("Ad blocker found! Disable adblock to continue.")
				.setCancelable(false)
				.setPositiveButton("OK", null)
				.show();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void _rippleRoundStroke(final View _view, final String _focus, final String _pressed, final double _round, final double _stroke, final String _strokeclr) {
		android.graphics.drawable.GradientDrawable GG = new android.graphics.drawable.GradientDrawable();
		GG.setColor(Color.parseColor(_focus));
		GG.setCornerRadius((float)_round);
		GG.setStroke((int) _stroke,
		Color.parseColor("#" + _strokeclr.replace("#", "")));
		android.graphics.drawable.RippleDrawable RE = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{ Color.parseColor(_pressed)}), GG, null);
		_view.setBackground(RE);
	}
	
	
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String,Object>>(){
			public int compare(HashMap<String,Object> _compareMap1, HashMap<String,Object> _compareMap2){
				if (_isNumber) {
					int _count1 = Integer.valueOf(_compareMap1.get(_key).toString());
					int _count2 = Integer.valueOf(_compareMap2.get(_key).toString());
					if (_Ascending) {
						return _count1 < _count2 ? -1 : _count1 < _count2 ? 1 : 0;
					} else {
						return _count1 > _count2 ? -1 : _count1 > _count2 ? 1 : 0;
					}
				} else {
					if (_Ascending) {
						return (_compareMap1.get(_key).toString()).compareTo(_compareMap2.get(_key).toString());
					} else {
						return (_compareMap2.get(_key).toString()).compareTo(_compareMap1.get(_key).toString());
					}
				}
			}});
		///Use true or false blocks if sorting number of listmap
	}
	
	
	public void _colorTransform(final ImageView _img, final String _hex) {
		_img.clearColorFilter(); 
		_img.setColorFilter(Color.parseColor(_hex.toString()));
	}
	
	
	public void _category_colour() {
		GradientDrawable gd1 = new GradientDrawable();
		gd1.setColor(0xFF23283B);
		gd1.setCornerRadius(14);
		
		C1.setBackground(gd1);
		C1.setElevation(6f);
		C1.setClipToOutline(true);
		C1.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd2 = new GradientDrawable();
		gd2.setColor(0xFF23283B);
		gd2.setCornerRadius(14);
		
		c2.setBackground(gd2);
		c2.setElevation(6f);
		c2.setClipToOutline(true);
		c2.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd3 = new GradientDrawable();
		gd3.setColor(0xFF23283B);
		gd3.setCornerRadius(14);
		
		c3.setBackground(gd3);
		c3.setElevation(6f);
		c3.setClipToOutline(true);
		c3.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd4 = new GradientDrawable();
		gd4.setColor(0xFF23283B);
		gd4.setCornerRadius(14);
		
		c4.setBackground(gd4);
		c4.setElevation(6f);
		c4.setClipToOutline(true);
		c4.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd5 = new GradientDrawable();
		gd5.setColor(0xFF23283B);
		gd5.setCornerRadius(14);
		
		c5.setBackground(gd5);
		c5.setElevation(6f);
		c5.setClipToOutline(true);
		c5.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd6 = new GradientDrawable();
		gd6.setColor(0xFF23283B);
		gd6.setCornerRadius(14);
		
		c6.setBackground(gd6);
		c6.setElevation(6f);
		c6.setClipToOutline(true);
		c6.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd7 = new GradientDrawable();
		gd7.setColor(0xFF23283B);
		gd7.setCornerRadius(14);
		
		c7.setBackground(gd7);
		c7.setElevation(6f);
		c7.setClipToOutline(true);
		c7.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd8 = new GradientDrawable();
		gd8.setColor(0xFF23283B);
		gd8.setCornerRadius(14);
		
		c8.setBackground(gd8);
		c8.setElevation(6f);
		c8.setClipToOutline(true);
		c8.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd9 = new GradientDrawable();
		gd9.setColor(0xFF23283B);
		gd9.setCornerRadius(14);
		
		c9.setBackground(gd9);
		c9.setElevation(6f);
		c9.setClipToOutline(true);
		c9.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd10 = new GradientDrawable();
		gd10.setColor(0xFF23283B);
		gd10.setCornerRadius(14);
		
		c10.setBackground(gd10);
		c10.setElevation(6f);
		c10.setClipToOutline(true);
		c10.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd11 = new GradientDrawable();
		gd11.setColor(0xFF23283B);
		gd11.setCornerRadius(14);
		
		c11.setBackground(gd11);
		c11.setElevation(6f);
		c11.setClipToOutline(true);
		c11.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd12 = new GradientDrawable();
		gd12.setColor(0xFF23283B);
		gd12.setCornerRadius(14);
		
		c12.setBackground(gd12);
		c12.setElevation(6f);
		c12.setClipToOutline(true);
		c12.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd13 = new GradientDrawable();
		gd13.setColor(0xFF23283B);
		gd13.setCornerRadius(14);
		
		c13.setBackground(gd13);
		c13.setElevation(6f);
		c13.setClipToOutline(true);
		c13.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd14 = new GradientDrawable();
		gd14.setColor(0xFF23283B);
		gd14.setCornerRadius(14);
		
		c14.setBackground(gd14);
		c14.setElevation(6f);
		c14.setClipToOutline(true);
		c14.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		
		GradientDrawable gd15 = new GradientDrawable();
		gd15.setColor(0xFF23283B);
		gd15.setCornerRadius(14);
		
		c15.setBackground(gd15);
		c15.setElevation(6f);
		c15.setClipToOutline(true);
		c15.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
		GradientDrawable gd16 = new GradientDrawable();
		gd16.setColor(0xFFFFFFFF);
		gd16.setCornerRadius(12);
		
		linear162.setBackground(gd16);
		linear162.setElevation(4f);
		linear162.setClipToOutline(true);
		linear162.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
	}
	
	
	public void _data() {
		View[] cards = {C1, c2, c3, c4, c5, c6, c7, c8, c9, c10, c11, c12, c13, c14, c15};
		
		TextView[] names = {
			textview93, textview94, textview95, textview96, textview97,
			textview98, textview99, textview100, textview101, textview102,
			textview103, textview104, textview105, textview106, textview107
		};
		
		ImageView[] images = {
			imageview48, imageview49, imageview50, imageview93, imageview94,
			imageview95, imageview96, imageview97, imageview98, imageview99,
			imageview100, imageview101, imageview102, imageview103, imageview104
		};
		
		for (int i = 0; i < cards.length; i++) {
			cards[i].setVisibility(View.GONE);
			images[i].setImageResource(R.drawable.cs_ff_2);
		}
		
		Game.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot snapshot) {
				
				for (DataSnapshot data : snapshot.getChildren()) {
					
					String option = data.child("option").getValue() == null ? "" : data.child("option").getValue().toString().trim();
					String category = data.child("category").getValue() == null ? "" : data.child("category").getValue().toString().trim();
					String img = data.child("img").getValue() == null ? "" : data.child("img").getValue().toString().trim();
					
					if (!option.startsWith("option")) {
						continue;
					}
					
					try {
						int index = Integer.parseInt(option.replace("option", "")) - 1;
						
						if (index >= 0 && index < cards.length) {
							
							names[index].setText(category);
							images[index].setImageResource(R.drawable.cs_ff_2);
							cards[index].setVisibility(View.VISIBLE);
							
							if (!img.equals("")) {
								Glide.with(getApplicationContext())
								.load(img)
								.placeholder(R.drawable.cs_ff_2)
								.error(R.drawable.cs_ff_2)
								.fallback(R.drawable.cs_ff_2)
								.diskCacheStrategy(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL)
								.skipMemoryCache(false)
								.timeout(25000)
								.dontAnimate()
								.into(images[index]);
							}
						}
						
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
			
			@Override
			public void onCancelled(DatabaseError error) {
			}
		});
	}
	
	
	public void _check_out_user_data() {
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null) {
			DatabaseReference ref = FirebaseDatabase.getInstance()
			.getReference("user")
			.child(currentUser.getUid());
			
			ref.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					if (!snapshot.exists()) return;
					
					double winning = 0;
					double bonus = 0;
					double deposit = 0;
					
					if (snapshot.hasChild("winning wallet")) {
						winning = Double.parseDouble(snapshot.child("winning wallet").getValue().toString());
						amount_won.setText(String.valueOf((long) winning));
					}
					
					if (snapshot.hasChild("bonus wallet")) {
						bonus = Double.parseDouble(snapshot.child("bonus wallet").getValue().toString());
					}
					
					if (snapshot.hasChild("deposit wallet")) {
						deposit = Double.parseDouble(snapshot.child("deposit wallet").getValue().toString());
					}
					
					cash1.setText(String.valueOf((long) (winning + bonus + deposit)));
					
					if (snapshot.hasChild("match played")) {
						mchplayed.setText(snapshot.child("match played").getValue().toString());
					}
					
					if (snapshot.hasChild("total kills")) {
						total_kills.setText(snapshot.child("total kills").getValue().toString());
					}
					
					if (snapshot.hasChild("username")) {
						username.setText(snapshot.child("username").getValue().toString());
					}
					
					if (snapshot.hasChild("fcm")) {
						try {
							if (snapshot.child("fcm").getValue().toString().equals("no")) {
								Switch1.setChecked(false);
							} else {
								Switch1.setChecked(true);
							}
						} catch (Exception e) {
							Switch1.setChecked(false);
						}
					} else {
						Switch1.setChecked(false);
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
				}
			});
		}
		DatabaseReference socialMediaRef = FirebaseDatabase.getInstance()
		.getReference("social media");
		
		socialMediaRef.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot snapshot) {
				
				String value = snapshot.child("whatsapp").getValue(String.class);
				
				if (value != null) {
					whatsapp = value;
				}
				
			}
			
			@Override
			public void onCancelled(DatabaseError error) {
				
			}
		});
	}
	
	public class Viewpager2Adapter extends PagerAdapter {
		
		Context _context;
		ArrayList<HashMap<String, Object>> _data;
		
		public Viewpager2Adapter(Context _ctx, ArrayList<HashMap<String, Object>> _arr) {
			_context = _ctx;
			_data = _arr;
		}
		
		public Viewpager2Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_context = getApplicationContext();
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public boolean isViewFromObject(View _view, Object _object) {
			return _view == _object;
		}
		
		@Override
		public void destroyItem(ViewGroup _container, int _position, Object _object) {
			_container.removeView((View) _object);
		}
		
		@Override
		public int getItemPosition(Object _object) {
			return super.getItemPosition(_object);
		}
		
		@Override
		public CharSequence getPageTitle(int pos) {
			// Use the Activity Event (onTabLayoutNewTabAdded) in order to use this method
			return "page " + String.valueOf(pos);
		}
		
		@Override
		public Object instantiateItem(ViewGroup _container,  final int _position) {
			View _view = LayoutInflater.from(_context).inflate(R.layout.add_slide, _container, false);
			
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			
			if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
				
				imageview1.setScaleType(ImageView.ScaleType.CENTER_CROP);
				
				imageview1.setBackgroundColor(Color.TRANSPARENT);
				
				imageview1.setClipToOutline(true);
				
				imageview1.post(new Runnable() {
					@Override
					public void run() {
						
						android.graphics.drawable.GradientDrawable gd =
						new android.graphics.drawable.GradientDrawable();
						
						gd.setColor(Color.TRANSPARENT);
						gd.setCornerRadius(20f);
						
						imageview1.setBackground(gd);
						
						imageview1.setClipToOutline(true);
					}
				});
			}
			if (_position == 0) {
				Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("img1", ""))).into(imageview1);
				imageview1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (!sp.getString("link1", "").equals("")) {
							intent.setAction(Intent.ACTION_VIEW);
							intent.setData(Uri.parse(sp.getString("link1", "")));
							startActivity(intent);
						}
					}
				});
			}
			if (_position == 1) {
				Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("img2", ""))).into(imageview1);
				imageview1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (!sp.getString("link2", "").equals("")) {
							intent.setAction(Intent.ACTION_VIEW);
							intent.setData(Uri.parse(sp.getString("link2", "")));
							startActivity(intent);
						}
					}
				});
			}
			if (_position == 2) {
				Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("img3", ""))).into(imageview1);
				imageview1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (!sp.getString("link3", "").equals("")) {
							intent.setAction(Intent.ACTION_VIEW);
							intent.setData(Uri.parse(sp.getString("link3", "")));
							startActivity(intent);
						}
					}
				});
			}
			if (_position == 3) {
				Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("img4", ""))).into(imageview1);
				imageview1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (!sp.getString("link4", "").equals("")) {
							intent.setAction(Intent.ACTION_VIEW);
							intent.setData(Uri.parse(sp.getString("link4", "")));
							startActivity(intent);
						}
					}
				});
			}
			if (_position == 4) {
				Glide.with(getApplicationContext()).load(Uri.parse(sp.getString("img5", ""))).into(imageview1);
				imageview1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (!sp.getString("link5", "").equals("")) {
							intent.setAction(Intent.ACTION_VIEW);
							intent.setData(Uri.parse(sp.getString("link5", "")));
							startActivity(intent);
						}
					}
				});
			}
			
			_container.addView(_view);
			return _view;
		}
	}
	
	public class RecyclerView1Adapter extends RecyclerView.Adapter<RecyclerView1Adapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public RecyclerView1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.ddffh, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT);
			_view.setLayoutParams(_lp);
			_rippleRoundStroke(linear1, "#FF000000", "#FF000000", 555, 0, "#FFFFFF");
			if (position == _position) {
				_rippleRoundStroke(linear1, "#FF6600FF", "#FF6600FF", 555, 0, "#FFFFFF");
				linear1.setAlpha((float)(1.0d));
			} else {
				_rippleRoundStroke(linear1, "#FF000000", "#FF000000", 555, 0, "#FFFFFF");
				linear1.setAlpha((float)(0.5d));
			}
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
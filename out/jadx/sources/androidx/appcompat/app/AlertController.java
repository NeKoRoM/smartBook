package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
class AlertController {

    /* JADX INFO: renamed from: A */
    NestedScrollView f2140A;

    /* JADX INFO: renamed from: C */
    private Drawable f2142C;

    /* JADX INFO: renamed from: D */
    private ImageView f2143D;

    /* JADX INFO: renamed from: E */
    private TextView f2144E;

    /* JADX INFO: renamed from: F */
    private TextView f2145F;

    /* JADX INFO: renamed from: G */
    private View f2146G;

    /* JADX INFO: renamed from: H */
    ListAdapter f2147H;

    /* JADX INFO: renamed from: J */
    private int f2149J;

    /* JADX INFO: renamed from: K */
    private int f2150K;

    /* JADX INFO: renamed from: L */
    int f2151L;

    /* JADX INFO: renamed from: M */
    int f2152M;

    /* JADX INFO: renamed from: N */
    int f2153N;

    /* JADX INFO: renamed from: O */
    int f2154O;

    /* JADX INFO: renamed from: P */
    private boolean f2155P;

    /* JADX INFO: renamed from: R */
    Handler f2157R;

    /* JADX INFO: renamed from: a */
    private final Context f2159a;

    /* JADX INFO: renamed from: b */
    final AppCompatDialog f2160b;

    /* JADX INFO: renamed from: c */
    private final Window f2161c;

    /* JADX INFO: renamed from: d */
    private final int f2162d;

    /* JADX INFO: renamed from: e */
    private CharSequence f2163e;

    /* JADX INFO: renamed from: f */
    private CharSequence f2164f;

    /* JADX INFO: renamed from: g */
    ListView f2165g;

    /* JADX INFO: renamed from: h */
    private View f2166h;

    /* JADX INFO: renamed from: i */
    private int f2167i;

    /* JADX INFO: renamed from: j */
    private int f2168j;

    /* JADX INFO: renamed from: k */
    private int f2169k;

    /* JADX INFO: renamed from: l */
    private int f2170l;

    /* JADX INFO: renamed from: m */
    private int f2171m;

    /* JADX INFO: renamed from: o */
    Button f2173o;

    /* JADX INFO: renamed from: p */
    private CharSequence f2174p;

    /* JADX INFO: renamed from: q */
    Message f2175q;

    /* JADX INFO: renamed from: r */
    private Drawable f2176r;

    /* JADX INFO: renamed from: s */
    Button f2177s;

    /* JADX INFO: renamed from: t */
    private CharSequence f2178t;

    /* JADX INFO: renamed from: u */
    Message f2179u;

    /* JADX INFO: renamed from: v */
    private Drawable f2180v;

    /* JADX INFO: renamed from: w */
    Button f2181w;

    /* JADX INFO: renamed from: x */
    private CharSequence f2182x;

    /* JADX INFO: renamed from: y */
    Message f2183y;

    /* JADX INFO: renamed from: z */
    private Drawable f2184z;

    /* JADX INFO: renamed from: n */
    private boolean f2172n = false;

    /* JADX INFO: renamed from: B */
    private int f2141B = 0;

    /* JADX INFO: renamed from: I */
    int f2148I = -1;

    /* JADX INFO: renamed from: Q */
    private int f2156Q = 0;

    /* JADX INFO: renamed from: S */
    private final View.OnClickListener f2158S = new View.OnClickListener() { // from class: androidx.appcompat.app.AlertController.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f2173o && (message3 = alertController.f2175q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f2177s || (message2 = alertController.f2179u) == null) {
                messageObtain = (view != alertController.f2181w || (message = alertController.f2183y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f2157R.obtainMessage(1, alertController2.f2160b).sendToTarget();
        }
    };

    /* JADX INFO: loaded from: classes.dex */
    public static class AlertParams {

        /* JADX INFO: renamed from: A */
        public int f2198A;

        /* JADX INFO: renamed from: B */
        public int f2199B;

        /* JADX INFO: renamed from: C */
        public int f2200C;

        /* JADX INFO: renamed from: D */
        public int f2201D;

        /* JADX INFO: renamed from: F */
        public boolean[] f2203F;

        /* JADX INFO: renamed from: G */
        public boolean f2204G;

        /* JADX INFO: renamed from: H */
        public boolean f2205H;

        /* JADX INFO: renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f2207J;

        /* JADX INFO: renamed from: K */
        public Cursor f2208K;

        /* JADX INFO: renamed from: L */
        public String f2209L;

        /* JADX INFO: renamed from: M */
        public String f2210M;

        /* JADX INFO: renamed from: N */
        public AdapterView.OnItemSelectedListener f2211N;

        /* JADX INFO: renamed from: O */
        public OnPrepareListViewListener f2212O;

        /* JADX INFO: renamed from: a */
        public final Context f2214a;

        /* JADX INFO: renamed from: b */
        public final LayoutInflater f2215b;

        /* JADX INFO: renamed from: d */
        public Drawable f2217d;

        /* JADX INFO: renamed from: f */
        public CharSequence f2219f;

        /* JADX INFO: renamed from: g */
        public View f2220g;

        /* JADX INFO: renamed from: h */
        public CharSequence f2221h;

        /* JADX INFO: renamed from: i */
        public CharSequence f2222i;

        /* JADX INFO: renamed from: j */
        public Drawable f2223j;

        /* JADX INFO: renamed from: k */
        public DialogInterface.OnClickListener f2224k;

        /* JADX INFO: renamed from: l */
        public CharSequence f2225l;

        /* JADX INFO: renamed from: m */
        public Drawable f2226m;

        /* JADX INFO: renamed from: n */
        public DialogInterface.OnClickListener f2227n;

        /* JADX INFO: renamed from: o */
        public CharSequence f2228o;

        /* JADX INFO: renamed from: p */
        public Drawable f2229p;

        /* JADX INFO: renamed from: q */
        public DialogInterface.OnClickListener f2230q;

        /* JADX INFO: renamed from: s */
        public DialogInterface.OnCancelListener f2232s;

        /* JADX INFO: renamed from: t */
        public DialogInterface.OnDismissListener f2233t;

        /* JADX INFO: renamed from: u */
        public DialogInterface.OnKeyListener f2234u;

        /* JADX INFO: renamed from: v */
        public CharSequence[] f2235v;

        /* JADX INFO: renamed from: w */
        public ListAdapter f2236w;

        /* JADX INFO: renamed from: x */
        public DialogInterface.OnClickListener f2237x;

        /* JADX INFO: renamed from: y */
        public int f2238y;

        /* JADX INFO: renamed from: z */
        public View f2239z;

        /* JADX INFO: renamed from: c */
        public int f2216c = 0;

        /* JADX INFO: renamed from: e */
        public int f2218e = 0;

        /* JADX INFO: renamed from: E */
        public boolean f2202E = false;

        /* JADX INFO: renamed from: I */
        public int f2206I = -1;

        /* JADX INFO: renamed from: P */
        public boolean f2213P = true;

        /* JADX INFO: renamed from: r */
        public boolean f2231r = true;

        public interface OnPrepareListViewListener {
            /* JADX INFO: renamed from: a */
            void m579a(ListView listView);
        }

        public AlertParams(Context context) {
            this.f2214a = context;
            this.f2215b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX INFO: renamed from: b */
        private void m577b(final AlertController alertController) {
            ListAdapter checkedItemAdapter;
            final RecycleListView recycleListView = (RecycleListView) this.f2215b.inflate(alertController.f2151L, (ViewGroup) null);
            if (this.f2204G) {
                checkedItemAdapter = this.f2208K == null ? new ArrayAdapter<CharSequence>(this.f2214a, alertController.f2152M, R.id.text1, this.f2235v) { // from class: androidx.appcompat.app.AlertController.AlertParams.1
                    @Override // android.widget.ArrayAdapter, android.widget.Adapter
                    public View getView(int i3, View view, ViewGroup viewGroup) {
                        View view2 = super.getView(i3, view, viewGroup);
                        boolean[] zArr = AlertParams.this.f2203F;
                        if (zArr != null && zArr[i3]) {
                            recycleListView.setItemChecked(i3, true);
                        }
                        return view2;
                    }
                } : new CursorAdapter(this.f2214a, this.f2208K, false) { // from class: androidx.appcompat.app.AlertController.AlertParams.2

                    /* JADX INFO: renamed from: b */
                    private final int f2242b;

                    /* JADX INFO: renamed from: c */
                    private final int f2243c;

                    {
                        Cursor cursor = getCursor();
                        this.f2242b = cursor.getColumnIndexOrThrow(AlertParams.this.f2209L);
                        this.f2243c = cursor.getColumnIndexOrThrow(AlertParams.this.f2210M);
                    }

                    @Override // android.widget.CursorAdapter
                    public void bindView(View view, Context context, Cursor cursor) {
                        ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f2242b));
                        recycleListView.setItemChecked(cursor.getPosition(), cursor.getInt(this.f2243c) == 1);
                    }

                    @Override // android.widget.CursorAdapter
                    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                        return AlertParams.this.f2215b.inflate(alertController.f2152M, viewGroup, false);
                    }
                };
            } else {
                int i3 = this.f2205H ? alertController.f2153N : alertController.f2154O;
                if (this.f2208K != null) {
                    checkedItemAdapter = new SimpleCursorAdapter(this.f2214a, i3, this.f2208K, new String[]{this.f2209L}, new int[]{R.id.text1});
                } else {
                    checkedItemAdapter = this.f2236w;
                    if (checkedItemAdapter == null) {
                        checkedItemAdapter = new CheckedItemAdapter(this.f2214a, i3, R.id.text1, this.f2235v);
                    }
                }
            }
            OnPrepareListViewListener onPrepareListViewListener = this.f2212O;
            if (onPrepareListViewListener != null) {
                onPrepareListViewListener.m579a(recycleListView);
            }
            alertController.f2147H = checkedItemAdapter;
            alertController.f2148I = this.f2206I;
            if (this.f2237x != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.3
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                        AlertParams.this.f2237x.onClick(alertController.f2160b, i4);
                        if (AlertParams.this.f2205H) {
                            return;
                        }
                        alertController.f2160b.dismiss();
                    }
                });
            } else if (this.f2207J != null) {
                recycleListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.app.AlertController.AlertParams.4
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                        boolean[] zArr = AlertParams.this.f2203F;
                        if (zArr != null) {
                            zArr[i4] = recycleListView.isItemChecked(i4);
                        }
                        AlertParams.this.f2207J.onClick(alertController.f2160b, i4, recycleListView.isItemChecked(i4));
                    }
                });
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2211N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.f2205H) {
                recycleListView.setChoiceMode(1);
            } else if (this.f2204G) {
                recycleListView.setChoiceMode(2);
            }
            alertController.f2165g = recycleListView;
        }

        /* JADX INFO: renamed from: a */
        public void m578a(AlertController alertController) {
            View view = this.f2220g;
            if (view != null) {
                alertController.m568l(view);
            } else {
                CharSequence charSequence = this.f2219f;
                if (charSequence != null) {
                    alertController.m572q(charSequence);
                }
                Drawable drawable = this.f2217d;
                if (drawable != null) {
                    alertController.m570n(drawable);
                }
                int i3 = this.f2216c;
                if (i3 != 0) {
                    alertController.m569m(i3);
                }
                int i4 = this.f2218e;
                if (i4 != 0) {
                    alertController.m569m(alertController.m562c(i4));
                }
            }
            CharSequence charSequence2 = this.f2221h;
            if (charSequence2 != null) {
                alertController.m571o(charSequence2);
            }
            CharSequence charSequence3 = this.f2222i;
            if (charSequence3 != null || this.f2223j != null) {
                alertController.m567k(-1, charSequence3, this.f2224k, null, this.f2223j);
            }
            CharSequence charSequence4 = this.f2225l;
            if (charSequence4 != null || this.f2226m != null) {
                alertController.m567k(-2, charSequence4, this.f2227n, null, this.f2226m);
            }
            CharSequence charSequence5 = this.f2228o;
            if (charSequence5 != null || this.f2229p != null) {
                alertController.m567k(-3, charSequence5, this.f2230q, null, this.f2229p);
            }
            if (this.f2235v != null || this.f2208K != null || this.f2236w != null) {
                m577b(alertController);
            }
            View view2 = this.f2239z;
            if (view2 != null) {
                if (this.f2202E) {
                    alertController.m575t(view2, this.f2198A, this.f2199B, this.f2200C, this.f2201D);
                    return;
                } else {
                    alertController.m574s(view2);
                    return;
                }
            }
            int i5 = this.f2238y;
            if (i5 != 0) {
                alertController.m573r(i5);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class ButtonHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private WeakReference f2252a;

        public ButtonHandler(DialogInterface dialogInterface) {
            this.f2252a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == -3 || i3 == -2 || i3 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f2252a.get(), message.what);
            } else {
                if (i3 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static class CheckedItemAdapter extends ArrayAdapter<CharSequence> {
        public CheckedItemAdapter(Context context, int i3, int i4, CharSequence[] charSequenceArr) {
            super(context, i3, i4, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: b */
        private final int f2253b;

        /* JADX INFO: renamed from: c */
        private final int f2254c;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.R.styleable.f2059m2);
            this.f2254c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.R.styleable.f2064n2, -1);
            this.f2253b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.R.styleable.f2069o2, -1);
        }

        /* JADX INFO: renamed from: b */
        public void m580b(boolean z2, boolean z3) {
            if (z3 && z2) {
                return;
            }
            setPadding(getPaddingLeft(), z2 ? getPaddingTop() : this.f2253b, getPaddingRight(), z3 ? getPaddingBottom() : this.f2254c);
        }
    }

    public AlertController(Context context, AppCompatDialog appCompatDialog, Window window) {
        this.f2159a = context;
        this.f2160b = appCompatDialog;
        this.f2161c = window;
        this.f2157R = new ButtonHandler(appCompatDialog);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, androidx.appcompat.R.styleable.f1897H, androidx.appcompat.R.attr.f1688o, 0);
        this.f2149J = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1902I, 0);
        this.f2150K = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1912K, 0);
        this.f2151L = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1922M, 0);
        this.f2152M = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1927N, 0);
        this.f2153N = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1937P, 0);
        this.f2154O = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1917L, 0);
        this.f2155P = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.f1932O, true);
        this.f2162d = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.f1907J, 0);
        typedArrayObtainStyledAttributes.recycle();
        appCompatDialog.supportRequestWindowFeature(1);
    }

    /* JADX INFO: renamed from: a */
    static boolean m550a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m550a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m551b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: f */
    static void m552f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    /* JADX INFO: renamed from: i */
    private ViewGroup m553i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: j */
    private int m554j() {
        int i3 = this.f2150K;
        return (i3 != 0 && this.f2156Q == 1) ? i3 : this.f2149J;
    }

    /* JADX INFO: renamed from: p */
    private void m555p(ViewGroup viewGroup, View view, int i3, int i4) {
        final View viewFindViewById = this.f2161c.findViewById(androidx.appcompat.R.id.f1770B);
        final View viewFindViewById2 = this.f2161c.findViewById(androidx.appcompat.R.id.f1769A);
        if (Build.VERSION.SDK_INT >= 23) {
            ViewCompat.m27895R0(view, i3, i4);
            if (viewFindViewById != null) {
                viewGroup.removeView(viewFindViewById);
            }
            if (viewFindViewById2 != null) {
                viewGroup.removeView(viewFindViewById2);
                return;
            }
            return;
        }
        if (viewFindViewById != null && (i3 & 1) == 0) {
            viewGroup.removeView(viewFindViewById);
            viewFindViewById = null;
        }
        if (viewFindViewById2 != null && (i3 & 2) == 0) {
            viewGroup.removeView(viewFindViewById2);
            viewFindViewById2 = null;
        }
        if (viewFindViewById == null && viewFindViewById2 == null) {
            return;
        }
        if (this.f2164f != null) {
            this.f2140A.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: androidx.appcompat.app.AlertController.2
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                /* JADX INFO: renamed from: a */
                public void mo576a(NestedScrollView nestedScrollView, int i5, int i6, int i7, int i8) {
                    AlertController.m552f(nestedScrollView, viewFindViewById, viewFindViewById2);
                }
            });
            this.f2140A.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.3
                @Override // java.lang.Runnable
                public void run() {
                    AlertController.m552f(AlertController.this.f2140A, viewFindViewById, viewFindViewById2);
                }
            });
            return;
        }
        ListView listView = this.f2165g;
        if (listView != null) {
            listView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: androidx.appcompat.app.AlertController.4
                @Override // android.widget.AbsListView.OnScrollListener
                public void onScroll(AbsListView absListView, int i5, int i6, int i7) {
                    AlertController.m552f(absListView, viewFindViewById, viewFindViewById2);
                }

                @Override // android.widget.AbsListView.OnScrollListener
                public void onScrollStateChanged(AbsListView absListView, int i5) {
                }
            });
            this.f2165g.post(new Runnable() { // from class: androidx.appcompat.app.AlertController.5
                @Override // java.lang.Runnable
                public void run() {
                    AlertController.m552f(AlertController.this.f2165g, viewFindViewById, viewFindViewById2);
                }
            });
            return;
        }
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m556u(ViewGroup viewGroup) {
        int i3;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f2173o = button;
        button.setOnClickListener(this.f2158S);
        if (TextUtils.isEmpty(this.f2174p) && this.f2176r == null) {
            this.f2173o.setVisibility(8);
            i3 = 0;
        } else {
            this.f2173o.setText(this.f2174p);
            Drawable drawable = this.f2176r;
            if (drawable != null) {
                int i4 = this.f2162d;
                drawable.setBounds(0, 0, i4, i4);
                this.f2173o.setCompoundDrawables(this.f2176r, null, null, null);
            }
            this.f2173o.setVisibility(0);
            i3 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f2177s = button2;
        button2.setOnClickListener(this.f2158S);
        if (TextUtils.isEmpty(this.f2178t) && this.f2180v == null) {
            this.f2177s.setVisibility(8);
        } else {
            this.f2177s.setText(this.f2178t);
            Drawable drawable2 = this.f2180v;
            if (drawable2 != null) {
                int i5 = this.f2162d;
                drawable2.setBounds(0, 0, i5, i5);
                this.f2177s.setCompoundDrawables(this.f2180v, null, null, null);
            }
            this.f2177s.setVisibility(0);
            i3 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f2181w = button3;
        button3.setOnClickListener(this.f2158S);
        if (TextUtils.isEmpty(this.f2182x) && this.f2184z == null) {
            this.f2181w.setVisibility(8);
        } else {
            this.f2181w.setText(this.f2182x);
            Drawable drawable3 = this.f2184z;
            if (drawable3 != null) {
                int i6 = this.f2162d;
                drawable3.setBounds(0, 0, i6, i6);
                this.f2181w.setCompoundDrawables(this.f2184z, null, null, null);
            }
            this.f2181w.setVisibility(0);
            i3 |= 4;
        }
        if (m561z(this.f2159a)) {
            if (i3 == 1) {
                m551b(this.f2173o);
            } else if (i3 == 2) {
                m551b(this.f2177s);
            } else if (i3 == 4) {
                m551b(this.f2181w);
            }
        }
        if (i3 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: v */
    private void m557v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f2161c.findViewById(androidx.appcompat.R.id.f1771C);
        this.f2140A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f2140A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f2145F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f2164f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f2140A.removeView(this.f2145F);
        if (this.f2165g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f2140A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f2140A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f2165g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: w */
    private void m558w(ViewGroup viewGroup) {
        View viewInflate = this.f2166h;
        if (viewInflate == null) {
            viewInflate = this.f2167i != 0 ? LayoutInflater.from(this.f2159a).inflate(this.f2167i, viewGroup, false) : null;
        }
        boolean z2 = viewInflate != null;
        if (!z2 || !m550a(viewInflate)) {
            this.f2161c.setFlags(131072, 131072);
        }
        if (!z2) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f2161c.findViewById(androidx.appcompat.R.id.f1805o);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f2172n) {
            frameLayout.setPadding(this.f2168j, this.f2169k, this.f2170l, this.f2171m);
        }
        if (this.f2165g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m559x(ViewGroup viewGroup) {
        if (this.f2146G != null) {
            viewGroup.addView(this.f2146G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f2161c.findViewById(androidx.appcompat.R.id.f1789U).setVisibility(8);
            return;
        }
        this.f2143D = (ImageView) this.f2161c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f2163e) || !this.f2155P) {
            this.f2161c.findViewById(androidx.appcompat.R.id.f1789U).setVisibility(8);
            this.f2143D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f2161c.findViewById(androidx.appcompat.R.id.f1801k);
        this.f2144E = textView;
        textView.setText(this.f2163e);
        int i3 = this.f2141B;
        if (i3 != 0) {
            this.f2143D.setImageResource(i3);
            return;
        }
        Drawable drawable = this.f2142C;
        if (drawable != null) {
            this.f2143D.setImageDrawable(drawable);
        } else {
            this.f2144E.setPadding(this.f2143D.getPaddingLeft(), this.f2143D.getPaddingTop(), this.f2143D.getPaddingRight(), this.f2143D.getPaddingBottom());
            this.f2143D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    private void m560y() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f2161c.findViewById(androidx.appcompat.R.id.f1816z);
        View viewFindViewById4 = viewFindViewById3.findViewById(androidx.appcompat.R.id.f1790V);
        View viewFindViewById5 = viewFindViewById3.findViewById(androidx.appcompat.R.id.f1804n);
        View viewFindViewById6 = viewFindViewById3.findViewById(androidx.appcompat.R.id.f1802l);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(androidx.appcompat.R.id.f1806p);
        m558w(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(androidx.appcompat.R.id.f1790V);
        View viewFindViewById8 = viewGroup.findViewById(androidx.appcompat.R.id.f1804n);
        View viewFindViewById9 = viewGroup.findViewById(androidx.appcompat.R.id.f1802l);
        ViewGroup viewGroupM553i = m553i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM553i2 = m553i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM553i3 = m553i(viewFindViewById9, viewFindViewById6);
        m557v(viewGroupM553i2);
        m556u(viewGroupM553i3);
        m559x(viewGroupM553i);
        boolean z2 = viewGroup.getVisibility() != 8;
        boolean z3 = (viewGroupM553i == null || viewGroupM553i.getVisibility() == 8) ? 0 : 1;
        boolean z4 = (viewGroupM553i3 == null || viewGroupM553i3.getVisibility() == 8) ? false : true;
        if (!z4 && viewGroupM553i2 != null && (viewFindViewById2 = viewGroupM553i2.findViewById(androidx.appcompat.R.id.f1785Q)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z3 != 0) {
            NestedScrollView nestedScrollView = this.f2140A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f2164f == null && this.f2165g == null) ? null : viewGroupM553i.findViewById(androidx.appcompat.R.id.f1788T);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM553i2 != null && (viewFindViewById = viewGroupM553i2.findViewById(androidx.appcompat.R.id.f1786R)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f2165g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m580b(z3, z4);
        }
        if (!z2) {
            View view = this.f2165g;
            if (view == null) {
                view = this.f2140A;
            }
            if (view != null) {
                m555p(viewGroupM553i2, view, z3 | (z4 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f2165g;
        if (listView2 == null || (listAdapter = this.f2147H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i3 = this.f2148I;
        if (i3 > -1) {
            listView2.setItemChecked(i3, true);
            listView2.setSelection(i3);
        }
    }

    /* JADX INFO: renamed from: z */
    private static boolean m561z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.R.attr.f1687n, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public int m562c(int i3) {
        TypedValue typedValue = new TypedValue();
        this.f2159a.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: d */
    public ListView m563d() {
        return this.f2165g;
    }

    /* JADX INFO: renamed from: e */
    public void m564e() {
        this.f2160b.setContentView(m554j());
        m560y();
    }

    /* JADX INFO: renamed from: g */
    public boolean m565g(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2140A;
        return nestedScrollView != null && nestedScrollView.m28732t(keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public boolean m566h(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2140A;
        return nestedScrollView != null && nestedScrollView.m28732t(keyEvent);
    }

    /* JADX INFO: renamed from: k */
    public void m567k(int i3, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f2157R.obtainMessage(i3, onClickListener);
        }
        if (i3 == -3) {
            this.f2182x = charSequence;
            this.f2183y = message;
            this.f2184z = drawable;
        } else if (i3 == -2) {
            this.f2178t = charSequence;
            this.f2179u = message;
            this.f2180v = drawable;
        } else {
            if (i3 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f2174p = charSequence;
            this.f2175q = message;
            this.f2176r = drawable;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m568l(View view) {
        this.f2146G = view;
    }

    /* JADX INFO: renamed from: m */
    public void m569m(int i3) {
        this.f2142C = null;
        this.f2141B = i3;
        ImageView imageView = this.f2143D;
        if (imageView != null) {
            if (i3 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f2143D.setImageResource(this.f2141B);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m570n(Drawable drawable) {
        this.f2142C = drawable;
        this.f2141B = 0;
        ImageView imageView = this.f2143D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f2143D.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m571o(CharSequence charSequence) {
        this.f2164f = charSequence;
        TextView textView = this.f2145F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m572q(CharSequence charSequence) {
        this.f2163e = charSequence;
        TextView textView = this.f2144E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m573r(int i3) {
        this.f2166h = null;
        this.f2167i = i3;
        this.f2172n = false;
    }

    /* JADX INFO: renamed from: s */
    public void m574s(View view) {
        this.f2166h = view;
        this.f2167i = 0;
        this.f2172n = false;
    }

    /* JADX INFO: renamed from: t */
    public void m575t(View view, int i3, int i4, int i5, int i6) {
        this.f2166h = view;
        this.f2167i = 0;
        this.f2172n = true;
        this.f2168j = i3;
        this.f2169k = i4;
        this.f2170l = i5;
        this.f2171m = i6;
    }
}

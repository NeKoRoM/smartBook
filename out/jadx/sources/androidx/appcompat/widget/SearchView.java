package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.cursoradapter.widget.CursorAdapter;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* JADX INFO: renamed from: d0 */
    static final PreQAutoCompleteTextViewReflector f3376d0;

    /* JADX INFO: renamed from: A */
    private OnSuggestionListener f3377A;

    /* JADX INFO: renamed from: B */
    private View.OnClickListener f3378B;

    /* JADX INFO: renamed from: C */
    private boolean f3379C;

    /* JADX INFO: renamed from: D */
    private boolean f3380D;

    /* JADX INFO: renamed from: E */
    CursorAdapter f3381E;

    /* JADX INFO: renamed from: F */
    private boolean f3382F;

    /* JADX INFO: renamed from: G */
    private CharSequence f3383G;

    /* JADX INFO: renamed from: H */
    private boolean f3384H;

    /* JADX INFO: renamed from: I */
    private boolean f3385I;

    /* JADX INFO: renamed from: J */
    private int f3386J;

    /* JADX INFO: renamed from: K */
    private boolean f3387K;

    /* JADX INFO: renamed from: L */
    private CharSequence f3388L;

    /* JADX INFO: renamed from: M */
    private CharSequence f3389M;

    /* JADX INFO: renamed from: N */
    private boolean f3390N;

    /* JADX INFO: renamed from: O */
    private int f3391O;

    /* JADX INFO: renamed from: P */
    SearchableInfo f3392P;

    /* JADX INFO: renamed from: Q */
    private Bundle f3393Q;

    /* JADX INFO: renamed from: R */
    private final Runnable f3394R;

    /* JADX INFO: renamed from: S */
    private Runnable f3395S;

    /* JADX INFO: renamed from: T */
    private final WeakHashMap f3396T;

    /* JADX INFO: renamed from: U */
    private final View.OnClickListener f3397U;

    /* JADX INFO: renamed from: V */
    View.OnKeyListener f3398V;

    /* JADX INFO: renamed from: W */
    private final TextView.OnEditorActionListener f3399W;

    /* JADX INFO: renamed from: a0 */
    private final AdapterView.OnItemClickListener f3400a0;

    /* JADX INFO: renamed from: b */
    final SearchAutoComplete f3401b;

    /* JADX INFO: renamed from: b0 */
    private final AdapterView.OnItemSelectedListener f3402b0;

    /* JADX INFO: renamed from: c */
    private final View f3403c;

    /* JADX INFO: renamed from: c0 */
    private TextWatcher f3404c0;

    /* JADX INFO: renamed from: d */
    private final View f3405d;

    /* JADX INFO: renamed from: f */
    private final View f3406f;

    /* JADX INFO: renamed from: g */
    final ImageView f3407g;

    /* JADX INFO: renamed from: h */
    final ImageView f3408h;

    /* JADX INFO: renamed from: i */
    final ImageView f3409i;

    /* JADX INFO: renamed from: j */
    final ImageView f3410j;

    /* JADX INFO: renamed from: k */
    private final View f3411k;

    /* JADX INFO: renamed from: l */
    private UpdatableTouchDelegate f3412l;

    /* JADX INFO: renamed from: m */
    private Rect f3413m;

    /* JADX INFO: renamed from: n */
    private Rect f3414n;

    /* JADX INFO: renamed from: o */
    private int[] f3415o;

    /* JADX INFO: renamed from: p */
    private int[] f3416p;

    /* JADX INFO: renamed from: q */
    private final ImageView f3417q;

    /* JADX INFO: renamed from: r */
    private final Drawable f3418r;

    /* JADX INFO: renamed from: s */
    private final int f3419s;

    /* JADX INFO: renamed from: t */
    private final int f3420t;

    /* JADX INFO: renamed from: u */
    private final Intent f3421u;

    /* JADX INFO: renamed from: v */
    private final Intent f3422v;

    /* JADX INFO: renamed from: w */
    private final CharSequence f3423w;

    /* JADX INFO: renamed from: x */
    private OnQueryTextListener f3424x;

    /* JADX INFO: renamed from: y */
    private OnCloseListener f3425y;

    /* JADX INFO: renamed from: z */
    View.OnFocusChangeListener f3426z;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m1757a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m1758b(SearchAutoComplete searchAutoComplete, int i3) {
            searchAutoComplete.setInputMethodMode(i3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnCloseListener {
        /* JADX INFO: renamed from: a */
        boolean mo1759a();
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnQueryTextListener {
        /* JADX INFO: renamed from: a */
        boolean mo1760a(String str);

        /* JADX INFO: renamed from: b */
        boolean mo1761b(String str);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnSuggestionListener {
        /* JADX INFO: renamed from: a */
        boolean m1762a(int i3);

        /* JADX INFO: renamed from: b */
        boolean m1763b(int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class PreQAutoCompleteTextViewReflector {

        /* JADX INFO: renamed from: a */
        private Method f3437a;

        /* JADX INFO: renamed from: b */
        private Method f3438b;

        /* JADX INFO: renamed from: c */
        private Method f3439c;

        PreQAutoCompleteTextViewReflector() {
            this.f3437a = null;
            this.f3438b = null;
            this.f3439c = null;
            m1764d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f3437a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f3438b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f3439c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* JADX INFO: renamed from: d */
        private static void m1764d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* JADX INFO: renamed from: a */
        void m1765a(AutoCompleteTextView autoCompleteTextView) {
            m1764d();
            Method method = this.f3438b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m1766b(AutoCompleteTextView autoCompleteTextView) {
            m1764d();
            Method method = this.f3437a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m1767c(AutoCompleteTextView autoCompleteTextView) {
            m1764d();
            Method method = this.f3439c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.SearchView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        boolean f3440d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3440d = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f3440d + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeValue(Boolean.valueOf(this.f3440d));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RestrictTo
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: g */
        private int f3441g;

        /* JADX INFO: renamed from: h */
        private SearchView f3442h;

        /* JADX INFO: renamed from: i */
        private boolean f3443i;

        /* JADX INFO: renamed from: j */
        final Runnable f3444j;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.f1690q);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3);
            this.f3444j = new Runnable() { // from class: androidx.appcompat.widget.SearchView.SearchAutoComplete.1
                @Override // java.lang.Runnable
                public void run() {
                    SearchAutoComplete.this.m1773d();
                }
            };
            this.f3441g = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i4 = configuration.screenHeightDp;
            if (i3 >= 960 && i4 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i3 >= 600) {
                return PsExtractor.AUDIO_STREAM;
            }
            if (i3 < 640 || i4 < 480) {
                return 160;
            }
            return PsExtractor.AUDIO_STREAM;
        }

        /* JADX INFO: renamed from: b */
        void m1771b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f3376d0.m1767c(this);
                return;
            }
            Api29Impl.m1758b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m1772c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* JADX INFO: renamed from: d */
        void m1773d() {
            if (this.f3443i) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f3443i = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f3441g <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f3443i) {
                removeCallbacks(this.f3444j);
                post(this.f3444j);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z2, int i3, Rect rect) {
            super.onFocusChanged(z2, i3, rect);
            this.f3442h.m1748H();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f3442h.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z2) {
            super.onWindowFocusChanged(z2);
            if (z2 && this.f3442h.hasFocus() && getVisibility() == 0) {
                this.f3443i = true;
                if (SearchView.m1737u(getContext())) {
                    m1771b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z2) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z2) {
                this.f3443i = false;
                removeCallbacks(this.f3444j);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f3443i = true;
                    return;
                }
                this.f3443i = false;
                removeCallbacks(this.f3444j);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f3442h = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f3441g = i3;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class UpdatableTouchDelegate extends TouchDelegate {

        /* JADX INFO: renamed from: a */
        private final View f3446a;

        /* JADX INFO: renamed from: b */
        private final Rect f3447b;

        /* JADX INFO: renamed from: c */
        private final Rect f3448c;

        /* JADX INFO: renamed from: d */
        private final Rect f3449d;

        /* JADX INFO: renamed from: e */
        private final int f3450e;

        /* JADX INFO: renamed from: f */
        private boolean f3451f;

        public UpdatableTouchDelegate(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f3450e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f3447b = new Rect();
            this.f3449d = new Rect();
            this.f3448c = new Rect();
            m1774a(rect, rect2);
            this.f3446a = view;
        }

        /* JADX INFO: renamed from: a */
        public void m1774a(Rect rect, Rect rect2) {
            this.f3447b.set(rect);
            this.f3449d.set(rect);
            Rect rect3 = this.f3449d;
            int i3 = this.f3450e;
            rect3.inset(-i3, -i3);
            this.f3448c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003c  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z2;
            boolean z3;
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z4 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z3 = this.f3451f;
                    if (z3 && !this.f3449d.contains(x2, y2)) {
                        z4 = z3;
                        z2 = false;
                    }
                } else if (action != 3) {
                    z2 = true;
                    z4 = false;
                } else {
                    z3 = this.f3451f;
                    this.f3451f = false;
                }
                z4 = z3;
                z2 = true;
            } else if (this.f3447b.contains(x2, y2)) {
                this.f3451f = true;
                z2 = true;
            } else {
                z2 = true;
                z4 = false;
            }
            if (!z4) {
                return false;
            }
            if (!z2 || this.f3448c.contains(x2, y2)) {
                Rect rect = this.f3448c;
                motionEvent.setLocation(x2 - rect.left, y2 - rect.top);
            } else {
                motionEvent.setLocation(this.f3446a.getWidth() / 2, this.f3446a.getHeight() / 2);
            }
            return this.f3446a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f3376d0 = Build.VERSION.SDK_INT < 29 ? new PreQAutoCompleteTextViewReflector() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1667M);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3413m = new Rect();
        this.f3414n = new Rect();
        this.f3415o = new int[2];
        this.f3416p = new int[2];
        this.f3394R = new Runnable() { // from class: androidx.appcompat.widget.SearchView.1
            @Override // java.lang.Runnable
            public void run() {
                SearchView.this.m1751N();
            }
        };
        this.f3395S = new Runnable() { // from class: androidx.appcompat.widget.SearchView.2
            @Override // java.lang.Runnable
            public void run() {
                CursorAdapter cursorAdapter = SearchView.this.f3381E;
                if (cursorAdapter instanceof SuggestionsAdapter) {
                    cursorAdapter.mo1793b(null);
                }
            }
        };
        this.f3396T = new WeakHashMap();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: androidx.appcompat.widget.SearchView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchView searchView = SearchView.this;
                if (view == searchView.f3407g) {
                    searchView.m1744D();
                    return;
                }
                if (view == searchView.f3409i) {
                    searchView.m1756z();
                    return;
                }
                if (view == searchView.f3408h) {
                    searchView.m1745E();
                } else if (view == searchView.f3410j) {
                    searchView.m1749I();
                } else if (view == searchView.f3401b) {
                    searchView.m1753p();
                }
            }
        };
        this.f3397U = onClickListener;
        this.f3398V = new View.OnKeyListener() { // from class: androidx.appcompat.widget.SearchView.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i4, KeyEvent keyEvent) {
                SearchView searchView = SearchView.this;
                if (searchView.f3392P == null) {
                    return false;
                }
                if (searchView.f3401b.isPopupShowing() && SearchView.this.f3401b.getListSelection() != -1) {
                    return SearchView.this.m1746F(view, i4, keyEvent);
                }
                if (SearchView.this.f3401b.m1772c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i4 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView2 = SearchView.this;
                searchView2.m1755x(0, null, searchView2.f3401b.getText().toString());
                return true;
            }
        };
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: androidx.appcompat.widget.SearchView.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                SearchView.this.m1745E();
                return true;
            }
        };
        this.f3399W = onEditorActionListener;
        AdapterView.OnItemClickListener onItemClickListener = new AdapterView.OnItemClickListener() { // from class: androidx.appcompat.widget.SearchView.8
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                SearchView.this.m1741A(i4, 0, null);
            }
        };
        this.f3400a0 = onItemClickListener;
        AdapterView.OnItemSelectedListener onItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.SearchView.9
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView adapterView, View view, int i4, long j3) {
                SearchView.this.m1742B(i4);
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView adapterView) {
            }
        };
        this.f3402b0 = onItemSelectedListener;
        this.f3404c0 = new TextWatcher() { // from class: androidx.appcompat.widget.SearchView.10
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
                SearchView.this.m1747G(charSequence);
            }
        };
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, R.styleable.f2074p2, i3, 0);
        ViewCompat.m27954u0(this, context, R.styleable.f2074p2, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        LayoutInflater.from(context).inflate(tintTypedArrayM1830v.m1844n(R.styleable.f2124z2, R.layout.f1836t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.f1778J);
        this.f3401b = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f3403c = findViewById(R.id.f1774F);
        View viewFindViewById = findViewById(R.id.f1777I);
        this.f3405d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f1784P);
        this.f3406f = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.f1772D);
        this.f3407g = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.f1775G);
        this.f3408h = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.f1773E);
        this.f3409i = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.f1779K);
        this.f3410j = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.f1776H);
        this.f3417q = imageView5;
        ViewCompat.m27861A0(viewFindViewById, tintTypedArrayM1830v.m1837g(R.styleable.f1865A2));
        ViewCompat.m27861A0(viewFindViewById2, tintTypedArrayM1830v.m1837g(R.styleable.f1885E2));
        imageView.setImageDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f1880D2));
        imageView2.setImageDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f2114x2));
        imageView3.setImageDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f2099u2));
        imageView4.setImageDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f1895G2));
        imageView5.setImageDrawable(tintTypedArrayM1830v.m1837g(R.styleable.f1880D2));
        this.f3418r = tintTypedArrayM1830v.m1837g(R.styleable.f1875C2);
        TooltipCompat.m1915a(imageView, getResources().getString(R.string.f1854p));
        this.f3419s = tintTypedArrayM1830v.m1844n(R.styleable.f1890F2, R.layout.f1835s);
        this.f3420t = tintTypedArrayM1830v.m1844n(R.styleable.f2104v2, 0);
        imageView.setOnClickListener(onClickListener);
        imageView3.setOnClickListener(onClickListener);
        imageView2.setOnClickListener(onClickListener);
        imageView4.setOnClickListener(onClickListener);
        searchAutoComplete.setOnClickListener(onClickListener);
        searchAutoComplete.addTextChangedListener(this.f3404c0);
        searchAutoComplete.setOnEditorActionListener(onEditorActionListener);
        searchAutoComplete.setOnItemClickListener(onItemClickListener);
        searchAutoComplete.setOnItemSelectedListener(onItemSelectedListener);
        searchAutoComplete.setOnKeyListener(this.f3398V);
        searchAutoComplete.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: androidx.appcompat.widget.SearchView.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z2) {
                SearchView searchView = SearchView.this;
                View.OnFocusChangeListener onFocusChangeListener = searchView.f3426z;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z2);
                }
            }
        });
        setIconifiedByDefault(tintTypedArrayM1830v.m1831a(R.styleable.f2119y2, true));
        int iM1836f = tintTypedArrayM1830v.m1836f(R.styleable.f2084r2, -1);
        if (iM1836f != -1) {
            setMaxWidth(iM1836f);
        }
        this.f3423w = tintTypedArrayM1830v.m1846p(R.styleable.f2109w2);
        this.f3383G = tintTypedArrayM1830v.m1846p(R.styleable.f1870B2);
        int iM1841k = tintTypedArrayM1830v.m1841k(R.styleable.f2094t2, -1);
        if (iM1841k != -1) {
            setImeOptions(iM1841k);
        }
        int iM1841k2 = tintTypedArrayM1830v.m1841k(R.styleable.f2089s2, -1);
        if (iM1841k2 != -1) {
            setInputType(iM1841k2);
        }
        setFocusable(tintTypedArrayM1830v.m1831a(R.styleable.f2079q2, true));
        tintTypedArrayM1830v.m1850w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f3421u = intent;
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f3422v = intent2;
        intent2.addFlags(DriveFile.MODE_READ_ONLY);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f3411k = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.appcompat.widget.SearchView.4
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    SearchView.this.m1752i();
                }
            });
        }
        m1727S(this.f3379C);
        m1723O();
    }

    /* JADX INFO: renamed from: J */
    private void m1720J() {
        post(this.f3394R);
    }

    /* JADX INFO: renamed from: K */
    private void m1721K(int i3) {
        Editable text = this.f3401b.getText();
        Cursor cursorMo28806c = this.f3381E.mo28806c();
        if (cursorMo28806c == null) {
            return;
        }
        if (!cursorMo28806c.moveToPosition(i3)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceMo1792a = this.f3381E.mo1792a(cursorMo28806c);
        if (charSequenceMo1792a != null) {
            setQuery(charSequenceMo1792a);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m1722M() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f3401b.getText());
        this.f3409i.setVisibility(!zIsEmpty || (this.f3379C && !this.f3390N) ? 0 : 8);
        Drawable drawable = this.f3409i.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m1723O() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f3401b;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m1735r(queryHint));
    }

    /* JADX INFO: renamed from: P */
    private void m1724P() {
        this.f3401b.setThreshold(this.f3392P.getSuggestThreshold());
        this.f3401b.setImeOptions(this.f3392P.getImeOptions());
        int inputType = this.f3392P.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f3392P.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f3401b.setInputType(inputType);
        CursorAdapter cursorAdapter = this.f3381E;
        if (cursorAdapter != null) {
            cursorAdapter.mo1793b(null);
        }
        if (this.f3392P.getSuggestAuthority() != null) {
            SuggestionsAdapter suggestionsAdapter = new SuggestionsAdapter(getContext(), this, this.f3392P, this.f3396T);
            this.f3381E = suggestionsAdapter;
            this.f3401b.setAdapter(suggestionsAdapter);
            ((SuggestionsAdapter) this.f3381E).m1799x(this.f3384H ? 2 : 1);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m1725Q() {
        this.f3406f.setVisibility((m1738v() && (this.f3408h.getVisibility() == 0 || this.f3410j.getVisibility() == 0)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: R */
    private void m1726R(boolean z2) {
        this.f3408h.setVisibility((this.f3382F && m1738v() && hasFocus() && (z2 || !this.f3387K)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: S */
    private void m1727S(boolean z2) {
        this.f3380D = z2;
        int i3 = 8;
        int i4 = z2 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f3401b.getText());
        this.f3407g.setVisibility(i4);
        m1726R(!zIsEmpty);
        this.f3403c.setVisibility(z2 ? 8 : 0);
        if (this.f3417q.getDrawable() != null && !this.f3379C) {
            i3 = 0;
        }
        this.f3417q.setVisibility(i3);
        m1722M();
        m1728T(zIsEmpty);
        m1725Q();
    }

    /* JADX INFO: renamed from: T */
    private void m1728T(boolean z2) {
        int i3 = 8;
        if (this.f3387K && !m1754t() && z2) {
            this.f3408h.setVisibility(8);
            i3 = 0;
        }
        this.f3410j.setVisibility(i3);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f1715g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f1716h);
    }

    /* JADX INFO: renamed from: j */
    private Intent m1729j(String str, Uri uri, String str2, String str3, int i3, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f3389M);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f3393Q;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i3 != 0) {
            intent.putExtra("action_key", i3);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f3392P.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: l */
    private Intent m1730l(Cursor cursor, int i3, String str) {
        int position;
        String strM1783o;
        try {
            String strM1783o2 = SuggestionsAdapter.m1783o(cursor, "suggest_intent_action");
            if (strM1783o2 == null) {
                strM1783o2 = this.f3392P.getSuggestIntentAction();
            }
            if (strM1783o2 == null) {
                strM1783o2 = "android.intent.action.SEARCH";
            }
            String str2 = strM1783o2;
            String strM1783o3 = SuggestionsAdapter.m1783o(cursor, "suggest_intent_data");
            if (strM1783o3 == null) {
                strM1783o3 = this.f3392P.getSuggestIntentData();
            }
            if (strM1783o3 != null && (strM1783o = SuggestionsAdapter.m1783o(cursor, "suggest_intent_data_id")) != null) {
                strM1783o3 = strM1783o3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + Uri.encode(strM1783o);
            }
            return m1729j(str2, strM1783o3 == null ? null : Uri.parse(strM1783o3), SuggestionsAdapter.m1783o(cursor, "suggest_intent_extra_data"), SuggestionsAdapter.m1783o(cursor, "suggest_intent_query"), i3, str);
        } catch (RuntimeException e3) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private Intent m1731m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3393Q;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX INFO: renamed from: n */
    private Intent m1732n(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* JADX INFO: renamed from: o */
    private void m1733o() {
        this.f3401b.dismissDropDown();
    }

    /* JADX INFO: renamed from: q */
    private void m1734q(View view, Rect rect) {
        view.getLocationInWindow(this.f3415o);
        getLocationInWindow(this.f3416p);
        int[] iArr = this.f3415o;
        int i3 = iArr[1];
        int[] iArr2 = this.f3416p;
        int i4 = i3 - iArr2[1];
        int i5 = iArr[0] - iArr2[0];
        rect.set(i5, i4, view.getWidth() + i5, view.getHeight() + i4);
    }

    /* JADX INFO: renamed from: r */
    private CharSequence m1735r(CharSequence charSequence) {
        if (!this.f3379C || this.f3418r == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f3401b.getTextSize()) * 1.25d);
        this.f3418r.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f3418r), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: s */
    private boolean m1736s() {
        Intent intent;
        SearchableInfo searchableInfo = this.f3392P;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        if (this.f3392P.getVoiceSearchLaunchWebSearch()) {
            intent = this.f3421u;
        } else {
            intent = this.f3392P.getVoiceSearchLaunchRecognizer() ? this.f3422v : null;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    private void setQuery(CharSequence charSequence) {
        this.f3401b.setText(charSequence);
        this.f3401b.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: u */
    static boolean m1737u(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: v */
    private boolean m1738v() {
        return (this.f3382F || this.f3387K) && !m1754t();
    }

    /* JADX INFO: renamed from: w */
    private void m1739w(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e3) {
            Log.e("SearchView", "Failed launch activity: " + intent, e3);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m1740y(int i3, int i4, String str) {
        Cursor cursorMo28806c = this.f3381E.mo28806c();
        if (cursorMo28806c == null || !cursorMo28806c.moveToPosition(i3)) {
            return false;
        }
        m1739w(m1730l(cursorMo28806c, i4, str));
        return true;
    }

    /* JADX INFO: renamed from: A */
    boolean m1741A(int i3, int i4, String str) {
        OnSuggestionListener onSuggestionListener = this.f3377A;
        if (onSuggestionListener != null && onSuggestionListener.m1763b(i3)) {
            return false;
        }
        m1740y(i3, 0, null);
        this.f3401b.setImeVisibility(false);
        m1733o();
        return true;
    }

    /* JADX INFO: renamed from: B */
    boolean m1742B(int i3) {
        OnSuggestionListener onSuggestionListener = this.f3377A;
        if (onSuggestionListener != null && onSuggestionListener.m1762a(i3)) {
            return false;
        }
        m1721K(i3);
        return true;
    }

    /* JADX INFO: renamed from: C */
    protected void m1743C(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: D */
    void m1744D() {
        m1727S(false);
        this.f3401b.requestFocus();
        this.f3401b.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f3378B;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: renamed from: E */
    void m1745E() {
        Editable text = this.f3401b.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        OnQueryTextListener onQueryTextListener = this.f3424x;
        if (onQueryTextListener == null || !onQueryTextListener.mo1761b(text.toString())) {
            if (this.f3392P != null) {
                m1755x(0, null, text.toString());
            }
            this.f3401b.setImeVisibility(false);
            m1733o();
        }
    }

    /* JADX INFO: renamed from: F */
    boolean m1746F(View view, int i3, KeyEvent keyEvent) {
        if (this.f3392P != null && this.f3381E != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i3 == 66 || i3 == 84 || i3 == 61) {
                return m1741A(this.f3401b.getListSelection(), 0, null);
            }
            if (i3 == 21 || i3 == 22) {
                this.f3401b.setSelection(i3 == 21 ? 0 : this.f3401b.length());
                this.f3401b.setListSelection(0);
                this.f3401b.clearListSelection();
                this.f3401b.m1771b();
                return true;
            }
            if (i3 == 19) {
                this.f3401b.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    void m1747G(CharSequence charSequence) {
        Editable text = this.f3401b.getText();
        this.f3389M = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        m1726R(!zIsEmpty);
        m1728T(zIsEmpty);
        m1722M();
        m1725Q();
        if (this.f3424x != null && !TextUtils.equals(charSequence, this.f3388L)) {
            this.f3424x.mo1760a(charSequence.toString());
        }
        this.f3388L = charSequence.toString();
    }

    /* JADX INFO: renamed from: H */
    void m1748H() {
        m1727S(m1754t());
        m1720J();
        if (this.f3401b.hasFocus()) {
            m1753p();
        }
    }

    /* JADX INFO: renamed from: I */
    void m1749I() {
        SearchableInfo searchableInfo = this.f3392P;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(m1732n(this.f3421u, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(m1731m(this.f3422v, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    /* JADX INFO: renamed from: L */
    public void m1750L(CharSequence charSequence, boolean z2) {
        this.f3401b.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f3401b;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f3389M = charSequence;
        }
        if (!z2 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m1745E();
    }

    /* JADX INFO: renamed from: N */
    void m1751N() {
        int[] iArr = this.f3401b.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f3405d.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f3406f.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* JADX INFO: renamed from: a */
    public void mo968a() {
        m1750L("", false);
        clearFocus();
        m1727S(true);
        this.f3401b.setImeOptions(this.f3391O);
        this.f3390N = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    /* JADX INFO: renamed from: b */
    public void mo969b() {
        if (this.f3390N) {
            return;
        }
        this.f3390N = true;
        int imeOptions = this.f3401b.getImeOptions();
        this.f3391O = imeOptions;
        this.f3401b.setImeOptions(imeOptions | 33554432);
        this.f3401b.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f3385I = true;
        super.clearFocus();
        this.f3401b.clearFocus();
        this.f3401b.setImeVisibility(false);
        this.f3385I = false;
    }

    public int getImeOptions() {
        return this.f3401b.getImeOptions();
    }

    public int getInputType() {
        return this.f3401b.getInputType();
    }

    public int getMaxWidth() {
        return this.f3386J;
    }

    public CharSequence getQuery() {
        return this.f3401b.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f3383G;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f3392P;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f3423w : getContext().getText(this.f3392P.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f3420t;
    }

    int getSuggestionRowLayout() {
        return this.f3419s;
    }

    public CursorAdapter getSuggestionsAdapter() {
        return this.f3381E;
    }

    /* JADX INFO: renamed from: i */
    void m1752i() {
        if (this.f3411k.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f3405d.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM1938b = ViewUtils.m1938b(this);
            int dimensionPixelSize = this.f3379C ? resources.getDimensionPixelSize(R.dimen.f1713e) + resources.getDimensionPixelSize(R.dimen.f1714f) : 0;
            this.f3401b.getDropDownBackground().getPadding(rect);
            this.f3401b.setDropDownHorizontalOffset(zM1938b ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f3401b.setDropDownWidth((((this.f3411k.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f3394R);
        post(this.f3395S);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (z2) {
            m1734q(this.f3401b, this.f3413m);
            Rect rect = this.f3414n;
            Rect rect2 = this.f3413m;
            rect.set(rect2.left, 0, rect2.right, i6 - i4);
            UpdatableTouchDelegate updatableTouchDelegate = this.f3412l;
            if (updatableTouchDelegate != null) {
                updatableTouchDelegate.m1774a(this.f3414n, this.f3413m);
                return;
            }
            UpdatableTouchDelegate updatableTouchDelegate2 = new UpdatableTouchDelegate(this.f3414n, this.f3413m, this.f3401b);
            this.f3412l = updatableTouchDelegate2;
            setTouchDelegate(updatableTouchDelegate2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i3, int i4) {
        int i5;
        if (m1754t()) {
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            int i6 = this.f3386J;
            size = i6 > 0 ? Math.min(i6, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f3386J;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i5 = this.f3386J) > 0) {
            size = Math.min(i5, size);
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        m1727S(savedState.f3440d);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3440d = m1754t();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        m1720J();
    }

    /* JADX INFO: renamed from: p */
    void m1753p() {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m1757a(this.f3401b);
            return;
        }
        PreQAutoCompleteTextViewReflector preQAutoCompleteTextViewReflector = f3376d0;
        preQAutoCompleteTextViewReflector.m1766b(this.f3401b);
        preQAutoCompleteTextViewReflector.m1765a(this.f3401b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i3, Rect rect) {
        if (this.f3385I || !isFocusable()) {
            return false;
        }
        if (m1754t()) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f3401b.requestFocus(i3, rect);
        if (zRequestFocus) {
            m1727S(false);
        }
        return zRequestFocus;
    }

    @RestrictTo
    public void setAppSearchData(Bundle bundle) {
        this.f3393Q = bundle;
    }

    public void setIconified(boolean z2) {
        if (z2) {
            m1756z();
        } else {
            m1744D();
        }
    }

    public void setIconifiedByDefault(boolean z2) {
        if (this.f3379C == z2) {
            return;
        }
        this.f3379C = z2;
        m1727S(z2);
        m1723O();
    }

    public void setImeOptions(int i3) {
        this.f3401b.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f3401b.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.f3386J = i3;
        requestLayout();
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.f3425y = onCloseListener;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f3426z = onFocusChangeListener;
    }

    public void setOnQueryTextListener(OnQueryTextListener onQueryTextListener) {
        this.f3424x = onQueryTextListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f3378B = onClickListener;
    }

    public void setOnSuggestionListener(OnSuggestionListener onSuggestionListener) {
        this.f3377A = onSuggestionListener;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f3383G = charSequence;
        m1723O();
    }

    public void setQueryRefinementEnabled(boolean z2) {
        this.f3384H = z2;
        CursorAdapter cursorAdapter = this.f3381E;
        if (cursorAdapter instanceof SuggestionsAdapter) {
            ((SuggestionsAdapter) cursorAdapter).m1799x(z2 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f3392P = searchableInfo;
        if (searchableInfo != null) {
            m1724P();
            m1723O();
        }
        boolean zM1736s = m1736s();
        this.f3387K = zM1736s;
        if (zM1736s) {
            this.f3401b.setPrivateImeOptions("nm");
        }
        m1727S(m1754t());
    }

    public void setSubmitButtonEnabled(boolean z2) {
        this.f3382F = z2;
        m1727S(m1754t());
    }

    public void setSuggestionsAdapter(CursorAdapter cursorAdapter) {
        this.f3381E = cursorAdapter;
        this.f3401b.setAdapter(cursorAdapter);
    }

    /* JADX INFO: renamed from: t */
    public boolean m1754t() {
        return this.f3380D;
    }

    /* JADX INFO: renamed from: x */
    void m1755x(int i3, String str, String str2) {
        getContext().startActivity(m1729j("android.intent.action.SEARCH", null, null, str2, i3, str));
    }

    /* JADX INFO: renamed from: z */
    void m1756z() {
        if (!TextUtils.isEmpty(this.f3401b.getText())) {
            this.f3401b.setText("");
            this.f3401b.requestFocus();
            this.f3401b.setImeVisibility(true);
        } else if (this.f3379C) {
            OnCloseListener onCloseListener = this.f3425y;
            if (onCloseListener == null || !onCloseListener.mo1759a()) {
                clearFocus();
                m1727S(true);
            }
        }
    }
}

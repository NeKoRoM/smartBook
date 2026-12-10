package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import com.unity3d.services.UnityAdsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private int f3459A;

    /* JADX INFO: renamed from: B */
    private int f3460B;

    /* JADX INFO: renamed from: o */
    private final SearchView f3461o;

    /* JADX INFO: renamed from: p */
    private final SearchableInfo f3462p;

    /* JADX INFO: renamed from: q */
    private final Context f3463q;

    /* JADX INFO: renamed from: r */
    private final WeakHashMap f3464r;

    /* JADX INFO: renamed from: s */
    private final int f3465s;

    /* JADX INFO: renamed from: t */
    private boolean f3466t;

    /* JADX INFO: renamed from: u */
    private int f3467u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f3468v;

    /* JADX INFO: renamed from: w */
    private int f3469w;

    /* JADX INFO: renamed from: x */
    private int f3470x;

    /* JADX INFO: renamed from: y */
    private int f3471y;

    /* JADX INFO: renamed from: z */
    private int f3472z;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class ChildViewCache {

        /* JADX INFO: renamed from: a */
        public final TextView f3473a;

        /* JADX INFO: renamed from: b */
        public final TextView f3474b;

        /* JADX INFO: renamed from: c */
        public final ImageView f3475c;

        /* JADX INFO: renamed from: d */
        public final ImageView f3476d;

        /* JADX INFO: renamed from: e */
        public final ImageView f3477e;

        public ChildViewCache(View view) {
            this.f3473a = (TextView) view.findViewById(R.id.text1);
            this.f3474b = (TextView) view.findViewById(R.id.text2);
            this.f3475c = (ImageView) view.findViewById(R.id.icon1);
            this.f3476d = (ImageView) view.findViewById(R.id.icon2);
            this.f3477e = (ImageView) view.findViewById(androidx.appcompat.R.id.f1809s);
        }
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f3466t = false;
        this.f3467u = 1;
        this.f3469w = -1;
        this.f3470x = -1;
        this.f3471y = -1;
        this.f3472z = -1;
        this.f3459A = -1;
        this.f3460B = -1;
        this.f3461o = searchView;
        this.f3462p = searchableInfo;
        this.f3465s = searchView.getSuggestionCommitIconResId();
        this.f3463q = context;
        this.f3464r = weakHashMap;
    }

    /* JADX INFO: renamed from: A */
    private void m1777A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f3464r.put(str, drawable.getConstantState());
        }
    }

    /* JADX INFO: renamed from: B */
    private void m1778B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    /* JADX INFO: renamed from: k */
    private Drawable m1779k(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f3464r.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX INFO: renamed from: l */
    private CharSequence m1780l(CharSequence charSequence) {
        if (this.f3468v == null) {
            TypedValue typedValue = new TypedValue();
            this.f3463q.getTheme().resolveAttribute(androidx.appcompat.R.attr.f1671Q, typedValue, true);
            this.f3468v = this.f3463q.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f3468v, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: m */
    private Drawable m1781m(ComponentName componentName) {
        PackageManager packageManager = this.f3463q.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.w("SuggestionsAdapter", e3.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private Drawable m1782n(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f3464r.containsKey(strFlattenToShortString)) {
            Drawable drawableM1781m = m1781m(componentName);
            this.f3464r.put(strFlattenToShortString, drawableM1781m != null ? drawableM1781m.getConstantState() : null);
            return drawableM1781m;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f3464r.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f3463q.getResources());
    }

    /* JADX INFO: renamed from: o */
    public static String m1783o(Cursor cursor, String str) {
        return m1789w(cursor, cursor.getColumnIndex(str));
    }

    /* JADX INFO: renamed from: p */
    private Drawable m1784p() {
        Drawable drawableM1782n = m1782n(this.f3462p.getSearchActivity());
        return drawableM1782n != null ? drawableM1782n : this.f3463q.getPackageManager().getDefaultActivityIcon();
    }

    /* JADX INFO: renamed from: q */
    private Drawable m1785q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m1797r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f3463q.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e3) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e3);
                }
                return drawableCreateFromStream;
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e4) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                }
                throw th;
            }
        } catch (FileNotFoundException e5) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e5.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e5.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: s */
    private Drawable m1786s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i3 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f3463q.getPackageName() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + i3;
            Drawable drawableM1779k = m1779k(str2);
            if (drawableM1779k != null) {
                return drawableM1779k;
            }
            Drawable drawable = ContextCompat.getDrawable(this.f3463q, i3);
            m1777A(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM1779k2 = m1779k(str);
            if (drawableM1779k2 != null) {
                return drawableM1779k2;
            }
            Drawable drawableM1785q = m1785q(Uri.parse(str));
            m1777A(str, drawableM1785q);
            return drawableM1785q;
        }
    }

    /* JADX INFO: renamed from: t */
    private Drawable m1787t(Cursor cursor) {
        int i3 = this.f3472z;
        if (i3 == -1) {
            return null;
        }
        Drawable drawableM1786s = m1786s(cursor.getString(i3));
        return drawableM1786s != null ? drawableM1786s : m1784p();
    }

    /* JADX INFO: renamed from: u */
    private Drawable m1788u(Cursor cursor) {
        int i3 = this.f3459A;
        if (i3 == -1) {
            return null;
        }
        return m1786s(cursor.getString(i3));
    }

    /* JADX INFO: renamed from: w */
    private static String m1789w(Cursor cursor, int i3) {
        if (i3 == -1) {
            return null;
        }
        try {
            return cursor.getString(i3);
        } catch (Exception e3) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m1790y(ImageView imageView, Drawable drawable, int i3) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i3);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* JADX INFO: renamed from: z */
    private void m1791z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: a */
    public CharSequence mo1792a(Cursor cursor) {
        String strM1783o;
        String strM1783o2;
        if (cursor == null) {
            return null;
        }
        String strM1783o3 = m1783o(cursor, "suggest_intent_query");
        if (strM1783o3 != null) {
            return strM1783o3;
        }
        if (this.f3462p.shouldRewriteQueryFromData() && (strM1783o2 = m1783o(cursor, "suggest_intent_data")) != null) {
            return strM1783o2;
        }
        if (!this.f3462p.shouldRewriteQueryFromText() || (strM1783o = m1783o(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM1783o;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: b */
    public void mo1793b(Cursor cursor) {
        if (this.f3466t) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo1793b(cursor);
            if (cursor != null) {
                this.f3469w = cursor.getColumnIndex("suggest_text_1");
                this.f3470x = cursor.getColumnIndex("suggest_text_2");
                this.f3471y = cursor.getColumnIndex("suggest_text_2_url");
                this.f3472z = cursor.getColumnIndex("suggest_icon_1");
                this.f3459A = cursor.getColumnIndex("suggest_icon_2");
                this.f3460B = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e3) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e3);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: d */
    public Cursor mo1794d(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f3461o.getVisibility() == 0 && this.f3461o.getWindowVisibility() == 0) {
            try {
                Cursor cursorM1798v = m1798v(this.f3462p, string, 50);
                if (cursorM1798v != null) {
                    cursorM1798v.getCount();
                    return cursorM1798v;
                }
            } catch (RuntimeException e3) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e3);
            }
        }
        return null;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: e */
    public void mo1795e(View view, Context context, Cursor cursor) {
        ChildViewCache childViewCache = (ChildViewCache) view.getTag();
        int i3 = this.f3460B;
        int i4 = i3 != -1 ? cursor.getInt(i3) : 0;
        if (childViewCache.f3473a != null) {
            m1791z(childViewCache.f3473a, m1789w(cursor, this.f3469w));
        }
        if (childViewCache.f3474b != null) {
            String strM1789w = m1789w(cursor, this.f3471y);
            CharSequence charSequenceM1780l = strM1789w != null ? m1780l(strM1789w) : m1789w(cursor, this.f3470x);
            if (TextUtils.isEmpty(charSequenceM1780l)) {
                TextView textView = childViewCache.f3473a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    childViewCache.f3473a.setMaxLines(2);
                }
            } else {
                TextView textView2 = childViewCache.f3473a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    childViewCache.f3473a.setMaxLines(1);
                }
            }
            m1791z(childViewCache.f3474b, charSequenceM1780l);
        }
        ImageView imageView = childViewCache.f3475c;
        if (imageView != null) {
            m1790y(imageView, m1787t(cursor), 4);
        }
        ImageView imageView2 = childViewCache.f3476d;
        if (imageView2 != null) {
            m1790y(imageView2, m1788u(cursor), 8);
        }
        int i5 = this.f3467u;
        if (i5 != 2 && (i5 != 1 || (i4 & 1) == 0)) {
            childViewCache.f3477e.setVisibility(8);
            return;
        }
        childViewCache.f3477e.setVisibility(0);
        childViewCache.f3477e.setTag(childViewCache.f3473a.getText());
        childViewCache.f3477e.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i3, view, viewGroup);
        } catch (RuntimeException e3) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e3);
            View viewMo28808g = mo28808g(this.f3463q, mo28806c(), viewGroup);
            if (viewMo28808g != null) {
                ((ChildViewCache) viewMo28808g.getTag()).f3473a.setText(e3.toString());
            }
            return viewMo28808g;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i3, view, viewGroup);
        } catch (RuntimeException e3) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e3);
            View viewMo1796h = mo1796h(this.f3463q, mo28806c(), viewGroup);
            if (viewMo1796h != null) {
                ((ChildViewCache) viewMo1796h.getTag()).f3473a.setText(e3.toString());
            }
            return viewMo1796h;
        }
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: h */
    public View mo1796h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo1796h = super.mo1796h(context, cursor, viewGroup);
        viewMo1796h.setTag(new ChildViewCache(viewMo1796h));
        ((ImageView) viewMo1796h.findViewById(androidx.appcompat.R.id.f1809s)).setImageResource(this.f3465s);
        return viewMo1796h;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m1778B(mo28806c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m1778B(mo28806c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f3461o.m1743C((CharSequence) tag);
        }
    }

    /* JADX INFO: renamed from: r */
    Drawable m1797r(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f3463q.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX INFO: renamed from: v */
    Cursor m1798v(SearchableInfo searchableInfo, String str, int i3) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i3 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i3));
        }
        return this.f3463q.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX INFO: renamed from: x */
    public void m1799x(int i3) {
        this.f3467u = i3;
    }
}

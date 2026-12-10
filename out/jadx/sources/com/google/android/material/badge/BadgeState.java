package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public final class BadgeState {

    /* JADX INFO: renamed from: a */
    private final State f82311a;

    /* JADX INFO: renamed from: b */
    private final State f82312b;

    /* JADX INFO: renamed from: c */
    final float f82313c;

    /* JADX INFO: renamed from: d */
    final float f82314d;

    /* JADX INFO: renamed from: e */
    final float f82315e;

    /* JADX INFO: renamed from: f */
    final float f82316f;

    /* JADX INFO: renamed from: g */
    final float f82317g;

    /* JADX INFO: renamed from: h */
    final float f82318h;

    /* JADX INFO: renamed from: i */
    final int f82319i;

    /* JADX INFO: renamed from: j */
    final int f82320j;

    /* JADX INFO: renamed from: k */
    int f82321k;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new Parcelable.Creator<State>() { // from class: com.google.android.material.badge.BadgeState.State.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i3) {
                return new State[i3];
            }
        };

        /* JADX INFO: renamed from: A */
        private Integer f82322A;

        /* JADX INFO: renamed from: B */
        private Integer f82323B;

        /* JADX INFO: renamed from: C */
        private Integer f82324C;

        /* JADX INFO: renamed from: D */
        private Integer f82325D;

        /* JADX INFO: renamed from: E */
        private Integer f82326E;

        /* JADX INFO: renamed from: F */
        private Boolean f82327F;

        /* JADX INFO: renamed from: b */
        private int f82328b;

        /* JADX INFO: renamed from: c */
        private Integer f82329c;

        /* JADX INFO: renamed from: d */
        private Integer f82330d;

        /* JADX INFO: renamed from: f */
        private Integer f82331f;

        /* JADX INFO: renamed from: g */
        private Integer f82332g;

        /* JADX INFO: renamed from: h */
        private Integer f82333h;

        /* JADX INFO: renamed from: i */
        private Integer f82334i;

        /* JADX INFO: renamed from: j */
        private Integer f82335j;

        /* JADX INFO: renamed from: k */
        private int f82336k;

        /* JADX INFO: renamed from: l */
        private String f82337l;

        /* JADX INFO: renamed from: m */
        private int f82338m;

        /* JADX INFO: renamed from: n */
        private int f82339n;

        /* JADX INFO: renamed from: o */
        private int f82340o;

        /* JADX INFO: renamed from: p */
        private Locale f82341p;

        /* JADX INFO: renamed from: q */
        private CharSequence f82342q;

        /* JADX INFO: renamed from: r */
        private CharSequence f82343r;

        /* JADX INFO: renamed from: s */
        private int f82344s;

        /* JADX INFO: renamed from: t */
        private int f82345t;

        /* JADX INFO: renamed from: u */
        private Integer f82346u;

        /* JADX INFO: renamed from: v */
        private Boolean f82347v;

        /* JADX INFO: renamed from: w */
        private Integer f82348w;

        /* JADX INFO: renamed from: x */
        private Integer f82349x;

        /* JADX INFO: renamed from: y */
        private Integer f82350y;

        /* JADX INFO: renamed from: z */
        private Integer f82351z;

        public State() {
            this.f82336k = 255;
            this.f82338m = -2;
            this.f82339n = -2;
            this.f82340o = -2;
            this.f82347v = Boolean.TRUE;
        }

        State(Parcel parcel) {
            this.f82336k = 255;
            this.f82338m = -2;
            this.f82339n = -2;
            this.f82340o = -2;
            this.f82347v = Boolean.TRUE;
            this.f82328b = parcel.readInt();
            this.f82329c = (Integer) parcel.readSerializable();
            this.f82330d = (Integer) parcel.readSerializable();
            this.f82331f = (Integer) parcel.readSerializable();
            this.f82332g = (Integer) parcel.readSerializable();
            this.f82333h = (Integer) parcel.readSerializable();
            this.f82334i = (Integer) parcel.readSerializable();
            this.f82335j = (Integer) parcel.readSerializable();
            this.f82336k = parcel.readInt();
            this.f82337l = parcel.readString();
            this.f82338m = parcel.readInt();
            this.f82339n = parcel.readInt();
            this.f82340o = parcel.readInt();
            this.f82342q = parcel.readString();
            this.f82343r = parcel.readString();
            this.f82344s = parcel.readInt();
            this.f82346u = (Integer) parcel.readSerializable();
            this.f82348w = (Integer) parcel.readSerializable();
            this.f82349x = (Integer) parcel.readSerializable();
            this.f82350y = (Integer) parcel.readSerializable();
            this.f82351z = (Integer) parcel.readSerializable();
            this.f82322A = (Integer) parcel.readSerializable();
            this.f82323B = (Integer) parcel.readSerializable();
            this.f82326E = (Integer) parcel.readSerializable();
            this.f82324C = (Integer) parcel.readSerializable();
            this.f82325D = (Integer) parcel.readSerializable();
            this.f82347v = (Boolean) parcel.readSerializable();
            this.f82341p = (Locale) parcel.readSerializable();
            this.f82327F = (Boolean) parcel.readSerializable();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f82328b);
            parcel.writeSerializable(this.f82329c);
            parcel.writeSerializable(this.f82330d);
            parcel.writeSerializable(this.f82331f);
            parcel.writeSerializable(this.f82332g);
            parcel.writeSerializable(this.f82333h);
            parcel.writeSerializable(this.f82334i);
            parcel.writeSerializable(this.f82335j);
            parcel.writeInt(this.f82336k);
            parcel.writeString(this.f82337l);
            parcel.writeInt(this.f82338m);
            parcel.writeInt(this.f82339n);
            parcel.writeInt(this.f82340o);
            CharSequence charSequence = this.f82342q;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f82343r;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f82344s);
            parcel.writeSerializable(this.f82346u);
            parcel.writeSerializable(this.f82348w);
            parcel.writeSerializable(this.f82349x);
            parcel.writeSerializable(this.f82350y);
            parcel.writeSerializable(this.f82351z);
            parcel.writeSerializable(this.f82322A);
            parcel.writeSerializable(this.f82323B);
            parcel.writeSerializable(this.f82326E);
            parcel.writeSerializable(this.f82324C);
            parcel.writeSerializable(this.f82325D);
            parcel.writeSerializable(this.f82347v);
            parcel.writeSerializable(this.f82341p);
            parcel.writeSerializable(this.f82327F);
        }
    }

    BadgeState(Context context, int i3, int i4, int i5, State state) {
        State state2 = new State();
        this.f82312b = state2;
        state = state == null ? new State() : state;
        if (i3 != 0) {
            state.f82328b = i3;
        }
        TypedArray typedArrayM74943a = m74943a(context, state.f82328b, i4, i5);
        Resources resources = context.getResources();
        this.f82313c = typedArrayM74943a.getDimensionPixelSize(R.styleable.f81721K, -1);
        this.f82319i = context.getResources().getDimensionPixelSize(R.dimen.f81356g0);
        this.f82320j = context.getResources().getDimensionPixelSize(R.dimen.f81360i0);
        this.f82314d = typedArrayM74943a.getDimensionPixelSize(R.styleable.f81825U, -1);
        this.f82315e = typedArrayM74943a.getDimension(R.styleable.f81805S, resources.getDimension(R.dimen.f81387w));
        this.f82317g = typedArrayM74943a.getDimension(R.styleable.f81855X, resources.getDimension(R.dimen.f81389x));
        this.f82316f = typedArrayM74943a.getDimension(R.styleable.f81710J, resources.getDimension(R.dimen.f81387w));
        this.f82318h = typedArrayM74943a.getDimension(R.styleable.f81815T, resources.getDimension(R.dimen.f81389x));
        boolean z2 = true;
        this.f82321k = typedArrayM74943a.getInt(R.styleable.f81930e0, 1);
        state2.f82336k = state.f82336k == -2 ? 255 : state.f82336k;
        if (state.f82338m != -2) {
            state2.f82338m = state.f82338m;
        } else if (typedArrayM74943a.hasValue(R.styleable.f81919d0)) {
            state2.f82338m = typedArrayM74943a.getInt(R.styleable.f81919d0, 0);
        } else {
            state2.f82338m = -1;
        }
        if (state.f82337l != null) {
            state2.f82337l = state.f82337l;
        } else if (typedArrayM74943a.hasValue(R.styleable.f81754N)) {
            state2.f82337l = typedArrayM74943a.getString(R.styleable.f81754N);
        }
        state2.f82342q = state.f82342q;
        state2.f82343r = state.f82343r == null ? context.getString(R.string.f81557v) : state.f82343r;
        state2.f82344s = state.f82344s == 0 ? R.plurals.f81504a : state.f82344s;
        state2.f82345t = state.f82345t == 0 ? R.string.f81505A : state.f82345t;
        if (state.f82347v != null && !state.f82347v.booleanValue()) {
            z2 = false;
        }
        state2.f82347v = Boolean.valueOf(z2);
        state2.f82339n = state.f82339n == -2 ? typedArrayM74943a.getInt(R.styleable.f81897b0, -2) : state.f82339n;
        state2.f82340o = state.f82340o == -2 ? typedArrayM74943a.getInt(R.styleable.f81908c0, -2) : state.f82340o;
        state2.f82332g = Integer.valueOf(state.f82332g == null ? typedArrayM74943a.getResourceId(R.styleable.f81732L, R.style.f81590f) : state.f82332g.intValue());
        state2.f82333h = Integer.valueOf(state.f82333h == null ? typedArrayM74943a.getResourceId(R.styleable.f81743M, 0) : state.f82333h.intValue());
        state2.f82334i = Integer.valueOf(state.f82334i == null ? typedArrayM74943a.getResourceId(R.styleable.f81835V, R.style.f81590f) : state.f82334i.intValue());
        state2.f82335j = Integer.valueOf(state.f82335j == null ? typedArrayM74943a.getResourceId(R.styleable.f81845W, 0) : state.f82335j.intValue());
        state2.f82329c = Integer.valueOf(state.f82329c == null ? m74942H(context, typedArrayM74943a, R.styleable.f81688H) : state.f82329c.intValue());
        state2.f82331f = Integer.valueOf(state.f82331f == null ? typedArrayM74943a.getResourceId(R.styleable.f81765O, R.style.f81593i) : state.f82331f.intValue());
        if (state.f82330d != null) {
            state2.f82330d = state.f82330d;
        } else if (typedArrayM74943a.hasValue(R.styleable.f81775P)) {
            state2.f82330d = Integer.valueOf(m74942H(context, typedArrayM74943a, R.styleable.f81775P));
        } else {
            state2.f82330d = Integer.valueOf(new TextAppearance(context, state2.f82331f.intValue()).m77359i().getDefaultColor());
        }
        state2.f82346u = Integer.valueOf(state.f82346u == null ? typedArrayM74943a.getInt(R.styleable.f81699I, 8388661) : state.f82346u.intValue());
        state2.f82348w = Integer.valueOf(state.f82348w == null ? typedArrayM74943a.getDimensionPixelSize(R.styleable.f81795R, resources.getDimensionPixelSize(R.dimen.f81358h0)) : state.f82348w.intValue());
        state2.f82349x = Integer.valueOf(state.f82349x == null ? typedArrayM74943a.getDimensionPixelSize(R.styleable.f81785Q, resources.getDimensionPixelSize(R.dimen.f81391y)) : state.f82349x.intValue());
        state2.f82350y = Integer.valueOf(state.f82350y == null ? typedArrayM74943a.getDimensionPixelOffset(R.styleable.f81865Y, 0) : state.f82350y.intValue());
        state2.f82351z = Integer.valueOf(state.f82351z == null ? typedArrayM74943a.getDimensionPixelOffset(R.styleable.f81941f0, 0) : state.f82351z.intValue());
        state2.f82322A = Integer.valueOf(state.f82322A == null ? typedArrayM74943a.getDimensionPixelOffset(R.styleable.f81875Z, state2.f82350y.intValue()) : state.f82322A.intValue());
        state2.f82323B = Integer.valueOf(state.f82323B == null ? typedArrayM74943a.getDimensionPixelOffset(R.styleable.f81952g0, state2.f82351z.intValue()) : state.f82323B.intValue());
        state2.f82326E = Integer.valueOf(state.f82326E == null ? typedArrayM74943a.getDimensionPixelOffset(R.styleable.f81886a0, 0) : state.f82326E.intValue());
        state2.f82324C = Integer.valueOf(state.f82324C == null ? 0 : state.f82324C.intValue());
        state2.f82325D = Integer.valueOf(state.f82325D == null ? 0 : state.f82325D.intValue());
        state2.f82327F = Boolean.valueOf(state.f82327F == null ? typedArrayM74943a.getBoolean(R.styleable.f81677G, false) : state.f82327F.booleanValue());
        typedArrayM74943a.recycle();
        if (state.f82341p == null) {
            state2.f82341p = Build.VERSION.SDK_INT >= 24 ? Locale.getDefault(Locale.Category.FORMAT) : Locale.getDefault();
        } else {
            state2.f82341p = state.f82341p;
        }
        this.f82311a = state;
    }

    /* JADX INFO: renamed from: H */
    private static int m74942H(Context context, TypedArray typedArray, int i3) {
        return MaterialResources.m77339a(context, typedArray, i3).getDefaultColor();
    }

    /* JADX INFO: renamed from: a */
    private TypedArray m74943a(Context context, int i3, int i4, int i5) {
        AttributeSet attributeSet;
        int styleAttribute;
        if (i3 != 0) {
            AttributeSet attributeSetM76556k = DrawableUtils.m76556k(context, i3, "badge");
            styleAttribute = attributeSetM76556k.getStyleAttribute();
            attributeSet = attributeSetM76556k;
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        return ThemeEnforcement.m77018i(context, attributeSet, R.styleable.f81666F, i4, styleAttribute == 0 ? i5 : styleAttribute, new int[0]);
    }

    /* JADX INFO: renamed from: A */
    int m74944A() {
        return this.f82312b.f82331f.intValue();
    }

    /* JADX INFO: renamed from: B */
    int m74945B() {
        return this.f82312b.f82323B.intValue();
    }

    /* JADX INFO: renamed from: C */
    int m74946C() {
        return this.f82312b.f82351z.intValue();
    }

    /* JADX INFO: renamed from: D */
    boolean m74947D() {
        return this.f82312b.f82338m != -1;
    }

    /* JADX INFO: renamed from: E */
    boolean m74948E() {
        return this.f82312b.f82337l != null;
    }

    /* JADX INFO: renamed from: F */
    boolean m74949F() {
        return this.f82312b.f82327F.booleanValue();
    }

    /* JADX INFO: renamed from: G */
    boolean m74950G() {
        return this.f82312b.f82347v.booleanValue();
    }

    /* JADX INFO: renamed from: I */
    void m74951I(int i3) {
        this.f82311a.f82324C = Integer.valueOf(i3);
        this.f82312b.f82324C = Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: J */
    void m74952J(int i3) {
        this.f82311a.f82325D = Integer.valueOf(i3);
        this.f82312b.f82325D = Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: K */
    void m74953K(int i3) {
        this.f82311a.f82336k = i3;
        this.f82312b.f82336k = i3;
    }

    /* JADX INFO: renamed from: b */
    int m74954b() {
        return this.f82312b.f82324C.intValue();
    }

    /* JADX INFO: renamed from: c */
    int m74955c() {
        return this.f82312b.f82325D.intValue();
    }

    /* JADX INFO: renamed from: d */
    int m74956d() {
        return this.f82312b.f82336k;
    }

    /* JADX INFO: renamed from: e */
    int m74957e() {
        return this.f82312b.f82329c.intValue();
    }

    /* JADX INFO: renamed from: f */
    int m74958f() {
        return this.f82312b.f82346u.intValue();
    }

    /* JADX INFO: renamed from: g */
    int m74959g() {
        return this.f82312b.f82348w.intValue();
    }

    /* JADX INFO: renamed from: h */
    int m74960h() {
        return this.f82312b.f82333h.intValue();
    }

    /* JADX INFO: renamed from: i */
    int m74961i() {
        return this.f82312b.f82332g.intValue();
    }

    /* JADX INFO: renamed from: j */
    int m74962j() {
        return this.f82312b.f82330d.intValue();
    }

    /* JADX INFO: renamed from: k */
    int m74963k() {
        return this.f82312b.f82349x.intValue();
    }

    /* JADX INFO: renamed from: l */
    int m74964l() {
        return this.f82312b.f82335j.intValue();
    }

    /* JADX INFO: renamed from: m */
    int m74965m() {
        return this.f82312b.f82334i.intValue();
    }

    /* JADX INFO: renamed from: n */
    int m74966n() {
        return this.f82312b.f82345t;
    }

    /* JADX INFO: renamed from: o */
    CharSequence m74967o() {
        return this.f82312b.f82342q;
    }

    /* JADX INFO: renamed from: p */
    CharSequence m74968p() {
        return this.f82312b.f82343r;
    }

    /* JADX INFO: renamed from: q */
    int m74969q() {
        return this.f82312b.f82344s;
    }

    /* JADX INFO: renamed from: r */
    int m74970r() {
        return this.f82312b.f82322A.intValue();
    }

    /* JADX INFO: renamed from: s */
    int m74971s() {
        return this.f82312b.f82350y.intValue();
    }

    /* JADX INFO: renamed from: t */
    int m74972t() {
        return this.f82312b.f82326E.intValue();
    }

    /* JADX INFO: renamed from: u */
    int m74973u() {
        return this.f82312b.f82339n;
    }

    /* JADX INFO: renamed from: v */
    int m74974v() {
        return this.f82312b.f82340o;
    }

    /* JADX INFO: renamed from: w */
    int m74975w() {
        return this.f82312b.f82338m;
    }

    /* JADX INFO: renamed from: x */
    Locale m74976x() {
        return this.f82312b.f82341p;
    }

    /* JADX INFO: renamed from: y */
    State m74977y() {
        return this.f82311a;
    }

    /* JADX INFO: renamed from: z */
    String m74978z() {
        return this.f82312b.f82337l;
    }
}

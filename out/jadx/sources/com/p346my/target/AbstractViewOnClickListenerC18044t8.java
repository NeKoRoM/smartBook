package com.p346my.target;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.t8 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC18044t8 extends ViewGroup implements InterfaceC18027s8, View.OnClickListener {

    /* JADX INFO: renamed from: A */
    public final int f129182A;

    /* JADX INFO: renamed from: B */
    public final int f129183B;

    /* JADX INFO: renamed from: C */
    public final int f129184C;

    /* JADX INFO: renamed from: D */
    public final int f129185D;

    /* JADX INFO: renamed from: E */
    public final int f129186E;

    /* JADX INFO: renamed from: F */
    public final int f129187F;

    /* JADX INFO: renamed from: G */
    public final int f129188G;

    /* JADX INFO: renamed from: H */
    public final int f129189H;

    /* JADX INFO: renamed from: I */
    public final int f129190I;

    /* JADX INFO: renamed from: J */
    public final int f129191J;

    /* JADX INFO: renamed from: K */
    public View f129192K;

    /* JADX INFO: renamed from: L */
    public int f129193L;

    /* JADX INFO: renamed from: M */
    public int f129194M;

    /* JADX INFO: renamed from: N */
    public int f129195N;

    /* JADX INFO: renamed from: O */
    public int f129196O;

    /* JADX INFO: renamed from: a */
    public final C17890l2 f129197a;

    /* JADX INFO: renamed from: b */
    public final C17778e9 f129198b;

    /* JADX INFO: renamed from: c */
    public final C17890l2 f129199c;

    /* JADX INFO: renamed from: d */
    public final View f129200d;

    /* JADX INFO: renamed from: e */
    public final View f129201e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18027s8.a f129202f;

    /* JADX INFO: renamed from: g */
    public final C18053u1 f129203g;

    /* JADX INFO: renamed from: h */
    public final Button f129204h;

    /* JADX INFO: renamed from: i */
    public final C17995q9 f129205i;

    /* JADX INFO: renamed from: j */
    public final C17995q9 f129206j;

    /* JADX INFO: renamed from: k */
    public final C17836i f129207k;

    /* JADX INFO: renamed from: l */
    public final ProgressBar f129208l;

    /* JADX INFO: renamed from: m */
    public final View f129209m;

    /* JADX INFO: renamed from: n */
    public final View f129210n;

    /* JADX INFO: renamed from: o */
    public final View f129211o;

    /* JADX INFO: renamed from: p */
    public final Button f129212p;

    /* JADX INFO: renamed from: q */
    public final TextView f129213q;

    /* JADX INFO: renamed from: r */
    public final TextView f129214r;

    /* JADX INFO: renamed from: s */
    public final TextView f129215s;

    /* JADX INFO: renamed from: t */
    public final C18062ua f129216t;

    /* JADX INFO: renamed from: u */
    public final Bitmap f129217u;

    /* JADX INFO: renamed from: v */
    public final Bitmap f129218v;

    /* JADX INFO: renamed from: w */
    public final Bitmap f129219w;

    /* JADX INFO: renamed from: x */
    public final Bitmap f129220x;

    /* JADX INFO: renamed from: y */
    public final Bitmap f129221y;

    /* JADX INFO: renamed from: z */
    public final int f129222z;

    public AbstractViewOnClickListenerC18044t8(View view, View view2, InterfaceC18027s8.a aVar, View view3, C17778e9 c17778e9, Context context) {
        super(context);
        this.f129202f = aVar;
        this.f129192K = view3;
        this.f129201e = view2;
        this.f129200d = view;
        this.f129198b = c17778e9;
        int iM116726a = c17778e9.m116726a(C17778e9.f128056j);
        this.f129185D = iM116726a;
        int iM116726a2 = c17778e9.m116726a(C17778e9.f128045V);
        this.f129191J = iM116726a2;
        this.f129188G = c17778e9.m116726a(C17778e9.f128043T);
        this.f129189H = c17778e9.m116726a(C17778e9.f128031H);
        this.f129190I = c17778e9.m116726a(C17778e9.f128046W);
        this.f129186E = c17778e9.m116726a(C17778e9.f128048Y);
        C17890l2 c17890l2 = new C17890l2(context);
        this.f129199c = c17890l2;
        c17890l2.setVisibility(8);
        c17890l2.setOnClickListener(this);
        c17890l2.setPadding(iM116726a);
        C18053u1 c18053u1 = new C18053u1(context);
        this.f129203g = c18053u1;
        c18053u1.setVisibility(8);
        c18053u1.setOnClickListener(this);
        C17881ka.m117164a(c18053u1, -2013265920, -1, -1, c17778e9.m116726a(C17778e9.f128051e), c17778e9.m116726a(C17778e9.f128052f));
        Button button = new Button(context);
        this.f129204h = button;
        button.setTextColor(-1);
        button.setLines(c17778e9.m116726a(C17778e9.f128053g));
        button.setTextSize(1, c17778e9.m116726a(C17778e9.f128054h));
        button.setMaxWidth(c17778e9.m116726a(C17778e9.f128050d));
        button.setOnClickListener(this);
        button.setBackgroundColor(0);
        button.setIncludeFontPadding(false);
        int iM116726a3 = c17778e9.m116726a(C17778e9.f128055i);
        this.f129222z = iM116726a3;
        this.f129182A = c17778e9.m116726a(C17778e9.f128059m);
        this.f129183B = c17778e9.m116726a(C17778e9.f128060n);
        int iM116726a4 = c17778e9.m116726a(C17778e9.f128064r);
        this.f129184C = iM116726a4;
        this.f129195N = c17778e9.m116726a(C17778e9.f128061o);
        this.f129187F = c17778e9.m116726a(C17778e9.f128062p);
        C17836i c17836i = new C17836i(context);
        this.f129207k = c17836i;
        c17836i.setFixedHeight(iM116726a4);
        this.f129219w = AbstractC17756d4.m116659c(context);
        this.f129220x = AbstractC17756d4.m116660d(context);
        this.f129221y = AbstractC17756d4.m116658b(context);
        this.f129217u = AbstractC17756d4.m116662f(context);
        this.f129218v = AbstractC17756d4.m116661e(context);
        C17995q9 c17995q9 = new C17995q9(context);
        this.f129205i = c17995q9;
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleLarge);
        this.f129208l = progressBar;
        progressBar.setVisibility(8);
        View view4 = new View(context);
        this.f129209m = view4;
        view4.setBackgroundColor(-1728053248);
        view4.setVisibility(8);
        View view5 = new View(context);
        this.f129211o = view5;
        View view6 = new View(context);
        this.f129210n = view6;
        TextView textView = new TextView(context);
        this.f129213q = textView;
        textView.setTextSize(1, c17778e9.m116726a(C17778e9.f128065s));
        textView.setTextColor(-1);
        textView.setMaxLines(c17778e9.m116726a(C17778e9.f128066t));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        TextView textView2 = new TextView(context);
        this.f129214r = textView2;
        textView2.setTextSize(1, c17778e9.m116726a(C17778e9.f128067u));
        textView2.setTextColor(-1);
        textView2.setMaxLines(c17778e9.m116726a(C17778e9.f128068v));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        Button button2 = new Button(context);
        this.f129212p = button2;
        button2.setLines(1);
        button2.setTextSize(1, c17778e9.m116726a(C17778e9.f128069w));
        button2.setEllipsize(truncateAt);
        button2.setIncludeFontPadding(false);
        button2.setMinimumWidth(iM116726a2);
        button2.setPadding(iM116726a3, 0, iM116726a3, 0);
        TextView textView3 = new TextView(context);
        this.f129215s = textView3;
        textView3.setPadding(c17778e9.m116726a(C17778e9.f128071y), 0, 0, 0);
        textView3.setTextColor(-1);
        textView3.setMaxLines(c17778e9.m116726a(C17778e9.f128025B));
        textView3.setIncludeFontPadding(false);
        textView3.setTextSize(1, c17778e9.m116726a(C17778e9.f128047X));
        C18062ua c18062ua = new C18062ua(context);
        this.f129216t = c18062ua;
        C17890l2 c17890l3 = new C17890l2(context);
        this.f129197a = c17890l3;
        c17890l3.setPadding(iM116726a);
        C17995q9 c17995q10 = new C17995q9(context);
        this.f129206j = c17995q10;
        C17881ka.m117165a(this, "ad_view");
        C17881ka.m117165a(textView, "title");
        C17881ka.m117165a(textView2, "description");
        C17881ka.m117165a(c17995q9, "image");
        C17881ka.m117165a(button2, C14170v8.h.f104138G0);
        C17881ka.m117165a(c17890l2, "dismiss");
        C17881ka.m117165a(c18053u1, "play");
        C17881ka.m117165a(c17995q10, "ads_logo");
        C17881ka.m117165a(view4, "media_dim");
        C17881ka.m117165a(view6, "top_dim");
        C17881ka.m117165a(view5, "bot_dim");
        C17881ka.m117165a(textView3, "age_bordering");
        C17881ka.m117165a(c17836i, "ad_choices");
        C17881ka.m117172b(c17890l3, "sound_button");
        if (view3 != null) {
            addView(view3);
        }
        addView(c17995q9);
        addView(view4);
        addView(view5);
        addView(view6);
        addView(view);
        addView(c17890l2);
        addView(textView);
        addView(textView2);
        addView(button2);
        addView(textView3);
        addView(c17995q10);
        addView(c17836i);
        addView(c18062ua);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.view.View, com.my.target.q9] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.View$OnClickListener, com.my.target.t8] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setClickArea(@NonNull C18100x0 c18100x0) {
        if (c18100x0.f129443m) {
            setOnClickListener(this);
            this.f129212p.setOnClickListener(this);
            return;
        }
        setOnClickListener(c18100x0.f129442l ? this : 0);
        this.f129212p.setEnabled(c18100x0.f129437g);
        this.f129212p.setOnClickListener(c18100x0.f129437g ? this : 0);
        this.f129213q.setOnClickListener(c18100x0.f129431a ? this : 0);
        this.f129215s.setOnClickListener((c18100x0.f129438h || c18100x0.f129439i) ? this : 0);
        this.f129214r.setOnClickListener(c18100x0.f129432b ? this : 0);
        this.f129205i.setOnClickListener(c18100x0.f129434d ? this : 0);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: a */
    public View mo117915a() {
        return this;
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: a */
    public void mo117916a(int i3, float f3) {
        this.f129216t.setDigit(i3);
        this.f129216t.setProgress(f3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: a */
    public void mo117917a(int i3, String str) {
        C18053u1 c18053u1;
        Bitmap bitmap;
        Button button;
        this.f129203g.setVisibility(0);
        int i4 = 1;
        if (i3 != 1) {
            i4 = 2;
            if (i3 == 2) {
                c18053u1 = this.f129203g;
                bitmap = this.f129220x;
            } else {
                this.f129203g.setImageBitmap(this.f129219w);
                this.f129196O = 0;
            }
            button = this.f129204h;
            if (str != null) {
                button.setVisibility(8);
            } else {
                button.setVisibility(0);
                this.f129204h.setText(str);
            }
        }
        c18053u1 = this.f129203g;
        bitmap = this.f129221y;
        c18053u1.setImageBitmap(bitmap);
        this.f129196O = i4;
        button = this.f129204h;
        if (str != null) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            this.f129204h.setText(str);
        }
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: a */
    public void mo117918a(boolean z2) {
        this.f129205i.setVisibility(z2 ? 0 : 4);
    }

    /* JADX INFO: renamed from: a */
    public boolean m117971a(int i3) {
        View view = this.f129192K;
        return ((double) C17881ka.m117158a(view != null ? view.getMeasuredWidth() : 0, this.f129205i.getMeasuredWidth())) * 1.6d <= ((double) i3);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: b */
    public void mo117919b() {
        this.f129199c.setVisibility(0);
        this.f129216t.setVisibility(8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: b */
    public void mo117920b(boolean z2) {
        this.f129208l.setVisibility(z2 ? 0 : 8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: c */
    public void mo117921c() {
        this.f129216t.setVisibility(8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: c */
    public void mo117922c(boolean z2) {
        this.f129209m.setVisibility(z2 ? 0 : 8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: d */
    public void mo117923d() {
        this.f129203g.setVisibility(8);
        this.f129204h.setVisibility(8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    /* JADX INFO: renamed from: e */
    public void mo117924e() {
        this.f129197a.setVisibility(8);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    @NonNull
    public View getCloseButton() {
        return this.f129199c;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC18027s8.a aVar;
        int i3;
        if (view == this.f129199c) {
            this.f129202f.mo117930l();
            return;
        }
        if (view == this.f129197a) {
            this.f129202f.mo117928g();
            return;
        }
        if (view == this.f129203g || view == this.f129204h) {
            this.f129202f.mo117926b(this.f129196O);
            return;
        }
        if (view == this.f129192K) {
            this.f129202f.mo117932n();
            return;
        }
        if (view == this.f129209m) {
            this.f129202f.mo117929i();
            return;
        }
        if (view == this.f129206j) {
            this.f129202f.mo117931m();
            return;
        }
        if (view == this.f129207k) {
            this.f129202f.mo117927c();
            return;
        }
        Button button = this.f129212p;
        if (view == button && button.isEnabled()) {
            aVar = this.f129202f;
            i3 = 2;
        } else {
            aVar = this.f129202f;
            i3 = 1;
        }
        aVar.mo117346a(null, i3);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    public void setBackgroundImage(@Nullable ImageData imageData) {
        this.f129205i.setImageData(imageData);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    public void setBanner(@NonNull C17720b4 c17720b4) {
        C18010r8 promoStyleSettings = c17720b4.getPromoStyleSettings();
        setBackgroundColor(promoStyleSettings.m117766a());
        int iM117786j = promoStyleSettings.m117786j();
        this.f129213q.setTextColor(promoStyleSettings.m117787k());
        this.f129214r.setTextColor(iM117786j);
        if (TextUtils.isEmpty(c17720b4.getAgeRestrictions()) && TextUtils.isEmpty(c17720b4.getAdvertisingLabel())) {
            this.f129215s.setVisibility(8);
        } else {
            String advertisingLabel = c17720b4.getAdvertisingLabel();
            if (!TextUtils.isEmpty(c17720b4.getAgeRestrictions()) && !TextUtils.isEmpty(c17720b4.getAdvertisingLabel())) {
                advertisingLabel = advertisingLabel + " ";
            }
            String str = advertisingLabel + c17720b4.getAgeRestrictions();
            this.f129215s.setVisibility(0);
            this.f129215s.setText(str);
        }
        ImageData closeIcon = c17720b4.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapM116819a = AbstractC17803g0.m116819a(this.f129198b.m116726a(C17778e9.f128064r));
            if (bitmapM116819a != null) {
                this.f129199c.m117207a(bitmapM116819a, false);
            }
        } else {
            this.f129199c.m117207a(closeIcon.getData(), true);
        }
        C17881ka.m117171b(this.f129212p, promoStyleSettings.m117774d(), promoStyleSettings.m117778f(), this.f129195N);
        this.f129212p.setTextColor(promoStyleSettings.m117786j());
        this.f129212p.setText(c17720b4.getCtaText());
        this.f129213q.setText(c17720b4.getTitle());
        this.f129214r.setText(c17720b4.getDescription());
        ImageData adIcon = c17720b4.getAdIcon();
        if (adIcon != null && adIcon.getBitmap() != null) {
            this.f129206j.setImageData(adIcon);
            this.f129206j.setOnClickListener(this);
        }
        C17732c adChoices = c17720b4.getAdChoices();
        if (adChoices != null) {
            this.f129207k.setImageBitmap(adChoices.m116544c().getBitmap());
            this.f129207k.setOnClickListener(this);
        } else {
            this.f129207k.setVisibility(8);
        }
        setClickArea(c17720b4.getClickArea());
    }

    @Override // com.p346my.target.InterfaceC18027s8
    public void setPanelColor(int i3) {
        this.f129211o.setBackgroundColor(i3);
        this.f129210n.setBackgroundColor(i3);
    }

    @Override // com.p346my.target.InterfaceC18027s8
    public void setSoundState(boolean z2) {
        C17890l2 c17890l2;
        String str;
        if (z2) {
            this.f129197a.m117207a(this.f129217u, false);
            c17890l2 = this.f129197a;
            str = "sound_on";
        } else {
            this.f129197a.m117207a(this.f129218v, false);
            c17890l2 = this.f129197a;
            str = "sound_off";
        }
        c17890l2.setContentDescription(str);
    }
}

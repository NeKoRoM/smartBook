package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ui */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC8921Ui extends AbstractC8527OL implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E = {"zJy5N3L509NIqOAGCBmq2SY7W4xK8HwT", "H2", "E", "vMyDxD7xbIgTd", "0bWjMiKAxESivC84rSJqWsF4vTTr4zpm", "NIsgbM1VoVKu1UXdUm6ipB03AExBFzGo", "hF", "2iAtRdiONhZPMieR3MSLVzPYox5YjbDW"};
    public static final int A0F;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public C9237Zs A05;
    public C8337LH A06;
    public C8923Uk A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final C8523OH A0B;
    public final Map<String, String> A0C;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{-30, -21, -24, -30, -22, -34, -14, -18, -12, -15, -30, -28, -23, -27, -80, -16, -24, -10, -10, -24, -15, -22, -24, -11, 40, 38, Ascii.CAN, 37, Ascii.SYN, Ascii.f52492US, Ascii.f52483FS, Ascii.SYN, Ascii.f52488RS};
    }

    static {
        A07();
        A0F = (int) (AbstractC8345LP.A02 * 24.0f);
    }

    public ViewOnClickListenerC8921Ui(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, C71551O c71551o, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, InterfaceC8355LZ interfaceC8355LZ) {
        this(c9237Zs, abstractC9379cD.A0Y(), c71551o, abstractC9379cD.A1P().A0G().A06(), interfaceC8208J7, interfaceC8409MR, c8738Rk, c8377Lv, abstractC9379cD.A1Q(), interfaceC8355LZ);
        this.A0B.A04(abstractC9379cD);
    }

    public ViewOnClickListenerC8921Ui(C9237Zs c9237Zs, String str, C71551O c71551o, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71601T c71601t) {
        this(c9237Zs, str, c71551o, false, interfaceC8208J7, interfaceC8409MR, c8738Rk, c8377Lv, c71601t);
    }

    public ViewOnClickListenerC8921Ui(C9237Zs c9237Zs, String str, C71551O c71551o, boolean z2, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71601T c71601t) {
        super(c9237Zs, c71551o);
        this.A0C = new HashMap();
        this.A05 = c9237Zs;
        this.A0A = z2;
        this.A0B = new C8523OH(c9237Zs, str, c8738Rk, c8377Lv, interfaceC8208J7, c71601t, interfaceC8409MR);
        setOnClickListener(this);
        AbstractC8385M3.A0G(1001, this);
    }

    public ViewOnClickListenerC8921Ui(C9237Zs c9237Zs, String str, C71551O c71551o, boolean z2, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, C8738Rk c8738Rk, C8377Lv c8377Lv, C71601T c71601t, InterfaceC8355LZ interfaceC8355LZ) {
        super(c9237Zs, c71551o);
        this.A0C = new HashMap();
        this.A05 = c9237Zs;
        this.A0A = z2;
        this.A0B = new C8523OH(c9237Zs, str, c8738Rk, c8377Lv, interfaceC8208J7, c71601t, interfaceC8409MR, interfaceC8355LZ);
        setOnClickListener(this);
        AbstractC8385M3.A0G(1001, this);
    }

    public static Bitmap A03(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void A05() {
        if (this.A0A && this.A09 != null) {
            this.A02 = A03(AbstractC8394MC.A03(this.A05, this.A09.contains(A04(12, 12, 10)) ? EnumC8393MB.MESSENGER : EnumC8393MB.WHATSAPP));
            this.A03 = new Paint();
            setPadding(A0F, 0, A0F, 0);
        }
    }

    private void A06() {
        if (this.A06 != null) {
            C8337LH c8337lh = this.A06;
            if (A0E[0].charAt(27) != 'K') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[6] = "Jn";
            strArr[1] = "nM";
            c8337lh.A06();
        }
        if (this.A07 != null) {
            this.A07.A04();
        }
    }

    public static boolean A08(AbstractC9379cD abstractC9379cD) {
        return ((long) abstractC9379cD.A1M()) > 0 && abstractC9379cD.A1K() >= 0;
    }

    public final void A09(String str) {
        if (TextUtils.isEmpty(this.A08) || TextUtils.isEmpty(this.A09)) {
            return;
        }
        A06();
        this.A0C.put(A04(0, 12, 6), str);
        this.A0B.A08(this.A08, this.A09, this.A0C);
    }

    public final boolean A0A(AbstractC9379cD abstractC9379cD, AbstractC8408MQ abstractC8408MQ) {
        if (this.A06 != null || !A08(abstractC9379cD) || abstractC9379cD.A1T().A01() == null || abstractC9379cD.A1T().A00() == null) {
            return false;
        }
        this.A07 = new C8923Uk(abstractC9379cD.A1K(), abstractC9379cD.A1M(), abstractC9379cD.A1L(), abstractC9379cD.A1T().A01(), abstractC9379cD.A1T().A00(), abstractC8408MQ, this);
        this.A06 = new C8337LH(abstractC9379cD.A1M(), this.A07);
        this.A06.A07();
        return true;
    }

    public C8523OH getCtaActionHelper() {
        return this.A0B;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            A09(A04(24, 9, 58));
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A06();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.A02 != null) {
            this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
            this.A01 = this.A02.getWidth();
            this.A00 = 12;
            int shift = (this.A01 + this.A00) / 2;
            canvas.save();
            canvas.translate(shift, 0.0f);
        }
        super.onDraw(canvas);
        if (this.A02 != null) {
            float width = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
            float textWidth = this.A01;
            float f3 = width - textWidth;
            float textWidth2 = this.A00;
            int i3 = (int) (f3 - textWidth2);
            int top = (getHeight() / 2) - (this.A01 / 2);
            int left = this.A01;
            Rect destRect = new Rect(i3, top, left + i3, this.A01 + top);
            canvas.drawBitmap(this.A02, this.A04, destRect, this.A03);
            canvas.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 != 0) {
            A06();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (!z2) {
            A06();
        }
    }

    public void setCreativeAsCtaLoggingHelper(C8341LL c8341ll) {
        this.A0B.A05(c8341ll);
    }

    public void setCta(C71561P c71561p, String str, Map<String, String> extraData) {
        setCta(c71561p, str, extraData, null);
    }

    public void setCta(C71561P c71561p, String str, Map<String, String> extraData, InterfaceC8355LZ interfaceC8355LZ, InterfaceC8522OG interfaceC8522OG) {
        setCta(c71561p, str, extraData, interfaceC8522OG);
        this.A0B.A06(interfaceC8355LZ);
    }

    public void setCta(C71561P c71561p, String str, Map<String, String> extraData, InterfaceC8522OG interfaceC8522OG) {
        this.A08 = str;
        this.A09 = c71561p.A05();
        this.A0C.putAll(extraData);
        this.A0B.A07(interfaceC8522OG);
        String strA04 = c71561p.A04();
        if (!TextUtils.isEmpty(strA04)) {
            String buttonText = this.A09;
            if (!TextUtils.isEmpty(buttonText)) {
                setText(strA04);
                A05();
                return;
            }
        }
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean z2) {
        this.A0B.A09(z2);
    }
}

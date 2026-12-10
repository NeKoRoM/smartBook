package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8489Nj extends LinearLayout {
    public static byte[] A0E;
    public static String[] A0F = {"SfnKd94fp0LIHLn5JRYBcVoydcWvvWC", "zcIUR0bnd2fDOpnzxhHInmQw6nqRGEtO", "", "Rlzv6bB7Czucpp1t79MjvCXFuIOZg8dc", "c1MACJD11uXVhN3Ickl6ZqMudEgzXQA", "WTgVZUaV9yT0hbCJXLqGbS", "77CVi", "3ZIeaeVMqGSC8jDTqrHFXNca0PmxnycW"};
    public static final int A0G;
    public static final int A0H;
    public static final Uri A0I;
    public static final View.OnTouchListener A0J;
    public ImageView A00;
    public ImageView A01;
    public ImageView A02;
    public ImageView A03;
    public LinearLayout A04;
    public InterfaceC8488Ni A05;
    public C8495Np A06;
    public String A07;
    public boolean A08;
    public final float A09;
    public final WebView A0A;
    public final C9237Zs A0B;
    public final InterfaceC8499Nt A0C;
    public final boolean A0D;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0E = new byte[]{-23, 8, 10, Ascii.DC2, -114, -73, -70, -66, -80, -22, 19, Ascii.SYN, Ascii.ESC, 5, Ascii.SYN, 8, -74, -41, -52, -43, -121, -43, -56, -37, -48, -35, -52, -121, -55, -39, -42, -34, -38, -52, -39, -6, -5, 8, Ascii.f52490SO, Ascii.f52480CR, -45, -5, 5, -6, 7, 4, Ascii.ETB, 36, Ascii.SUB, 40, 37, Ascii.f52492US, Ascii.SUB, -28, Ascii.f52492US, 36, 42, Ascii.ESC, 36, 42, -28, Ascii.ETB, Ascii.f52481EM, 42, Ascii.f52492US, 37, 36, -28, Ascii.f52482FF, -1, -5, Ascii.f52480CR, Ascii.DC2, Ascii.f52488RS, Ascii.f52483FS, -35, Ascii.DLE, Ascii.f52484GS, 19, 33, Ascii.f52488RS, Ascii.CAN, 19, -35, Ascii.DC2, Ascii.ETB, 33, Ascii.f52488RS, Ascii.f52483FS, Ascii.DC4, -68, -56, -56, -60, -114, -125, -125, -53, -53, -53, -126, -70, -75, -73, -71, -74, -61, -61, -65, -126, -73, -61, -63};
    }

    static {
        A0A();
        A0G = Color.rgb(224, 224, 224);
        A0I = AbstractC8325L5.A00(A06(90, 23, 25));
        A0J = new ViewOnTouchListenerC8483Nd();
        A0H = Color.argb(34, 0, 0, 0);
    }

    public C8489Nj(C9237Zs c9237Zs, WebView webView) {
        this(c9237Zs, webView, false);
    }

    public C8489Nj(C9237Zs c9237Zs, WebView webView, boolean z2) {
        super(c9237Zs);
        this.A09 = getResources().getDisplayMetrics().density;
        this.A0C = new C8939V0(this);
        this.A0A = webView;
        this.A0B = c9237Zs;
        this.A08 = AbstractC8188In.A06(c9237Zs);
        this.A0D = z2;
        A08();
    }

    private void A08() {
        int buttonSizePx;
        int i3 = (int) (this.A09 * 50.0f);
        AbstractC8385M3.A0M(this, -1);
        setGravity(16);
        this.A01 = new ImageView(this.A0B);
        this.A01.setContentDescription(A06(4, 5, 16));
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.BROWSER_CLOSE));
        this.A01.setOnTouchListener(A0J);
        this.A01.setOnClickListener(new ViewOnClickListenerC8484Ne(this));
        addView(this.A01, layoutParams);
        if (this.A08 && !C8187Im.A2j(this.A0B)) {
            this.A00 = new ImageView(this.A0B);
            this.A00.setEnabled(false);
            this.A00.setAlpha(0.3f);
            this.A00.setContentDescription(A06(0, 4, 108));
            ViewGroup.LayoutParams backButtonParams = new LinearLayout.LayoutParams(i3, i3);
            this.A00.setScaleType(ImageView.ScaleType.CENTER);
            this.A00.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.BACK_ARROW));
            this.A00.setOnTouchListener(A0J);
            this.A00.setOnClickListener(new ViewOnClickListenerC8485Nf(this));
            addView(this.A00, backButtonParams);
        }
        this.A06 = new C8495Np(this.A0B);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        if (this.A08 || C8187Im.A2j(this.A0B)) {
            buttonSizePx = 1056964608;
        } else {
            buttonSizePx = 1065353216;
        }
        layoutParams2.weight = buttonSizePx;
        this.A06.setGravity(17);
        if (C8187Im.A2j(this.A0B) && !this.A0D) {
            this.A04 = new LinearLayout(this.A0B);
            this.A04.setOrientation(1);
            LinearLayout linearLayout = this.A04;
            int i4 = (int) (this.A09 * 2.0f);
            int buttonSizePx2 = (int) (this.A09 * 2.0f);
            linearLayout.setPadding(0, i4, 0, buttonSizePx2);
            layoutParams2.setMarginStart(0);
            addView(this.A04, layoutParams2);
            ImageView imageView = new ImageView(this.A0B);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageBitmap(AbstractC8394MC.A01(EnumC8393MB.HANDLER));
            int i5 = (int) (this.A09 * 4.0f);
            int buttonSizePx3 = (int) (this.A09 * 4.0f);
            imageView.setPadding(0, i5, 0, buttonSizePx3);
            this.A04.addView(imageView, new LinearLayout.LayoutParams(-1, -2));
            LinearLayout.LayoutParams titleViewsParams = new LinearLayout.LayoutParams(-1, -2);
            this.A04.addView(this.A06, titleViewsParams);
        } else {
            addView(this.A06, layoutParams2);
        }
        if (this.A08 && !C8187Im.A2j(this.A0B)) {
            this.A02 = new ImageView(this.A0B);
            this.A02.setEnabled(false);
            this.A02.setAlpha(0.3f);
            this.A02.setContentDescription(A06(9, 7, 105));
            ViewGroup.LayoutParams titleViewsParams2 = new LinearLayout.LayoutParams(i3, i3);
            this.A02.setScaleType(ImageView.ScaleType.CENTER);
            this.A02.setImageBitmap(AbstractC8394MC.A02(EnumC8393MB.BACK_ARROW));
            this.A02.setOnTouchListener(A0J);
            this.A02.setOnClickListener(new ViewOnClickListenerC8486Ng(this));
            addView(this.A02, titleViewsParams2);
        }
        this.A03 = new ImageView(this.A0B);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i3, i3);
        this.A03.setContentDescription(A06(16, 19, 44));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(A0J);
        this.A03.setOnClickListener(new ViewOnClickListenerC8487Nh(this));
        addView(this.A03, layoutParams3);
        A09();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    private void A09() {
        PackageManager packageManager = this.A0B.getPackageManager();
        Bitmap bitmapA01 = null;
        if (packageManager != null) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent(A06(46, 26, 123), A0I), 65536);
            if (listQueryIntentActivities.isEmpty()) {
                this.A03.setVisibility(8);
            } else if (listQueryIntentActivities.size() == 1 && listQueryIntentActivities.get(0).activityInfo != null) {
                if (A06(72, 18, 116).equals(listQueryIntentActivities.get(0).activityInfo.packageName)) {
                    EnumC8393MB enumC8393MB = EnumC8393MB.BROWSER_LAUNCH_CHROME;
                    if (A0F[2].length() == 9) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0F;
                    strArr[4] = "u6Y9G9nX8SS9WzQYhqSHhnICOqiH6N8";
                    strArr[0] = "u87jsv4Qx8TBqcflHkBU630hheaj5W5";
                    bitmapA01 = AbstractC8394MC.A01(enumC8393MB);
                } else {
                    bitmapA01 = AbstractC8394MC.A01(EnumC8393MB.BROWSER_LAUNCH_NATIVE);
                }
            } else {
                bitmapA01 = AbstractC8394MC.A01(EnumC8393MB.BROWSER_LAUNCH_NATIVE);
            }
        }
        if (C8187Im.A2j(this.A0B)) {
            this.A03.setVisibility(0);
            bitmapA01 = AbstractC8394MC.A01(EnumC8393MB.BROWSER_LAUNCH_NATIVE);
        }
        this.A03.setImageBitmap(bitmapA01);
    }

    public InterfaceC8499Nt getBrowserNavigationListener() {
        return this.A0C;
    }

    public void setListener(InterfaceC8488Ni interfaceC8488Ni) {
        this.A05 = interfaceC8488Ni;
    }

    public void setTitle(String str) {
        this.A06.setTitle(str);
    }

    public void setUrl(String str) {
        this.A07 = str;
        if (TextUtils.isEmpty(this.A07) || A06(35, 11, 94).equals(this.A07)) {
            this.A06.setSubtitle(null);
            this.A03.setEnabled(false);
            this.A03.setColorFilter(new PorterDuffColorFilter(A0G, PorterDuff.Mode.SRC_IN));
        } else {
            this.A06.setSubtitle(this.A07);
            this.A03.setEnabled(true);
            this.A03.setColorFilter((ColorFilter) null);
        }
    }
}

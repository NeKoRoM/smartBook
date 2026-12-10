package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.55 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC738155 implements Runnable {
    public static byte[] A07;
    public static String[] A08 = {"YAUr0vF6CX8YQIb3U2BTwiKsPx4egdml", "mCzYZBoaiKXOzjUHkKBQEDESozpM1xd6", "icS38dGHdjVFjizVfUSTymHnsbTrfSoO", "cz24QPO5JMZmQB4F0QhCndjSq8meDVtx", "FtYcbE5Uq8HUJyIzKb3J4QjvmALEd3tS", "OczTw8YbFDCs0vVm57WwAmFlfg0gTpir", "toWNn3QT1tQgvY3MKWHjSENw", "YozzgSFsuZbL3IkC1bDOEp8MFgumFV8x"};
    public OverScroller A01;
    public int A02;
    public int A03;
    public final /* synthetic */ C7980FL A06;
    public Interpolator A00 = C7980FL.A1A;
    public boolean A04 = false;
    public boolean A05 = false;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = bArrCopyOfRange[i6];
            if (A08[6].length() == 25) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "lXzWc938MQZaj6BgS1Y9BEfSDAuAR6qF";
            strArr[5] = "B8zmNNge3ag7Hwi7A1PWi4fqxiL6HNqU";
            bArrCopyOfRange[i6] = (byte) ((b3 - i5) - 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {64, 68, Ascii.f52490SO, 65, 81, 96, 93, 90, 90};
        String[] strArr = A08;
        if (strArr[1].charAt(2) != strArr[5].charAt(2)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[7] = "TeOjcoFpg61NRcWtZ7RqEgvJb0vCzhPX";
        strArr2[0] = "wzSzDJFWC0w6xe3VuPJPH24U0YXOvF2u";
        A07 = bArr;
    }

    static {
        A03();
    }

    public RunnableC738155(C7980FL c7980fl) {
        this.A06 = c7980fl;
        this.A01 = new OverScroller(c7980fl.getContext(), C7980FL.A1A);
    }

    private float A00(float f3) {
        return (float) Math.sin((f3 - 0.5f) * 0.47123894f);
    }

    private int A01(int i3, int i4, int i5, int i6) {
        int absDx;
        int containerSize = Math.abs(i3);
        int delta = Math.abs(i4);
        int duration = containerSize > delta ? 1 : 0;
        int halfContainerSize = (int) Math.sqrt((i5 * i5) + (i6 * i6));
        int absDx2 = (int) Math.sqrt((i3 * i3) + (i4 * i4));
        C7980FL c7980fl = this.A06;
        int width = duration != 0 ? c7980fl.getWidth() : c7980fl.getHeight();
        int velocity = width / 2;
        float fA00 = velocity + (velocity * A00(Math.min(1.0f, (absDx2 * 1.0f) / width)));
        if (halfContainerSize > 0) {
            absDx = Math.round(Math.abs(fA00 / halfContainerSize) * 1000.0f) * 4;
        } else {
            if (duration == 0) {
                containerSize = delta;
            }
            absDx = (int) (((containerSize / width) + 1.0f) * 300.0f);
        }
        int iMin = Math.min(absDx, 2000);
        int absDx3 = A08[2].charAt(23);
        if (absDx3 != 110) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[7] = "0orcdyFTKXkoGK9yWPRw9CMcRo5SNB9j";
        strArr[0] = "sq5WBRFpbSiYOu42pzh1wsqhDGiHcevd";
        return iMin;
    }

    private final void A04() {
        this.A05 = false;
        this.A04 = true;
    }

    private final void A05() {
        this.A04 = false;
        if (this.A05) {
            A07();
        }
    }

    private final void A06(int i3, int i4, int i5, int i6) {
        A0B(i3, i4, A01(i3, i4, i5, i6));
    }

    public final void A07() {
        if (this.A04) {
            this.A05 = true;
        } else {
            this.A06.removeCallbacks(this);
            AbstractC72833T.A0D(this.A06, this);
        }
    }

    public final void A08() {
        this.A06.removeCallbacks(this);
        this.A01.abortAnimation();
    }

    public final void A09(int i3, int i4) {
        this.A06.setScrollState(2);
        this.A03 = 0;
        this.A02 = 0;
        this.A01.fling(0, 0, i3, i4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        A07();
    }

    public final void A0A(int i3, int i4) {
        A06(i3, i4, 0, 0);
    }

    public final void A0B(int i3, int i4, int i5) {
        A0C(i3, i4, i5, C7980FL.A1A);
    }

    public final void A0C(int i3, int i4, int i5, Interpolator interpolator) {
        if (this.A00 != interpolator) {
            this.A00 = interpolator;
            this.A01 = new OverScroller(this.A06.getContext(), interpolator);
        }
        this.A06.setScrollState(2);
        this.A03 = 0;
        this.A02 = 0;
        this.A01.startScroll(0, 0, i3, i4, i5);
        if (Build.VERSION.SDK_INT < 23) {
            OverScroller overScroller = this.A01;
            if (A08[2].charAt(23) != 'n') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "88zIldbbkktihn9hTQ4sgRWvKPoy0Har";
            strArr[5] = "wazVAycqzf9kUc8ZZnvbPZ6jaLgaodB2";
            overScroller.computeScrollOffset();
        }
        A07();
    }

    public final void A0D(int i3, int i4, Interpolator interpolator) {
        int iA01 = A01(i3, i4, 0, 0);
        if (interpolator == null) {
            interpolator = C7980FL.A1A;
        }
        A0C(i3, i4, iA01, interpolator);
        if (A08[6].length() == 25) {
            throw new RuntimeException();
        }
        A08[3] = "4ylqCkbib8Hqjgb9G4JU7JWl2ANwoVnp";
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A06.A06 == null) {
            A08();
            return;
        }
        A04();
        this.A06.A1I();
        OverScroller overScroller = this.A01;
        AbstractC737751 abstractC737751 = this.A06.A06.A02;
        if (overScroller.computeScrollOffset()) {
            int[] iArr = this.A06.A16;
            int overscrollX = overScroller.getCurrX();
            int velY = overScroller.getCurrY();
            int vresult = overscrollX - this.A02;
            int velX = velY - this.A03;
            int iA1d = 0;
            int iA1e = 0;
            this.A02 = overscrollX;
            this.A03 = velY;
            int i3 = 0;
            int i4 = 0;
            if (this.A06.A1u(vresult, velX, iArr, null, 1)) {
                vresult -= iArr[0];
                velX -= iArr[1];
            }
            if (this.A06.A04 != null) {
                this.A06.A1J();
                this.A06.A1K();
                AbstractC72452q.A01(A02(0, 9, BuildConfig.API_LEVEL));
                C7980FL c7980fl = this.A06;
                C737953 c737953 = this.A06.A0s;
                String[] strArr = A08;
                if (strArr[7].charAt(6) != strArr[0].charAt(6)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A08;
                strArr2[1] = "nozOsXlmQMzJhvkopjwZaheFFVNTeY58";
                strArr2[5] = "LtzfvJebeScyRtmgs1USyUey2pVvSmq5";
                c7980fl.A1h(c737953);
                if (vresult != 0) {
                    AbstractC73644o abstractC73644o = this.A06.A06;
                    C73724w c73724w = this.A06.A0r;
                    C7980FL c7980fl2 = this.A06;
                    if (A08[4].charAt(19) != '9') {
                        A08[4] = "aF9lT9JucYAVgVWisB0rNkK4be7J2iGb";
                        iA1d = abstractC73644o.A1d(vresult, c73724w, c7980fl2.A0s);
                        i3 = vresult - iA1d;
                    } else {
                        iA1d = abstractC73644o.A1d(vresult, c73724w, c7980fl2.A0s);
                        i3 = vresult - iA1d;
                    }
                }
                if (velX != 0) {
                    AbstractC73644o abstractC73644o2 = this.A06.A06;
                    C73724w c73724w2 = this.A06.A0r;
                    if (A08[4].charAt(19) != 57) {
                        String[] strArr3 = A08;
                        strArr3[7] = "UcFH7yF8zZNprQitZtXhkmlCMHIdnioP";
                        strArr3[0] = "hCBROqFKcvdbLIHuO2wEis8Nwj1iktft";
                        iA1e = abstractC73644o2.A1e(velX, c73724w2, this.A06.A0s);
                        i4 = velX - iA1e;
                    } else {
                        iA1e = abstractC73644o2.A1e(velX, c73724w2, this.A06.A0s);
                        i4 = velX - iA1e;
                    }
                }
                AbstractC72452q.A00();
                this.A06.A1O();
                this.A06.A1L();
                this.A06.A1n(false);
                if (abstractC737751 != null && !abstractC737751.A0E() && abstractC737751.A0F()) {
                    int x2 = this.A06.A0s.A03();
                    if (x2 == 0) {
                        abstractC737751.A09();
                    } else if (abstractC737751.A07() >= x2) {
                        abstractC737751.A0A(x2 - 1);
                        abstractC737751.A04(vresult - i3, velX - i4);
                    } else {
                        int y2 = vresult - i3;
                        if (A08[4].charAt(19) != 57) {
                            String[] strArr4 = A08;
                            strArr4[1] = "2vzJUgZGYJyf60lr7OoRSSfYHAbPRQwN";
                            strArr4[5] = "FZzkKBCO3vggmWhfitA4hZZwekV7eOzC";
                            abstractC737751.A04(y2, velX - i4);
                        } else {
                            abstractC737751.A04(y2, velX - i4);
                        }
                    }
                }
            }
            if (!this.A06.A0v.isEmpty()) {
                this.A06.invalidate();
            }
            if (this.A06.getOverScrollMode() != 2) {
                C7980FL c7980fl3 = this.A06;
                String[] strArr5 = A08;
                if (strArr5[7].charAt(6) != strArr5[0].charAt(6)) {
                    throw new RuntimeException();
                }
                A08[6] = CampaignEx.JSON_KEY_AD_K;
                c7980fl3.A1Z(vresult, velX);
            }
            int dy = iA1d;
            int hresult = iA1e;
            if (!this.A06.A1t(dy, hresult, i3, i4, null, 1) && (i3 != 0 || i4 != 0)) {
                int x3 = (int) overScroller.getCurrVelocity();
                int dx = 0;
                if (i3 != overscrollX) {
                    if (i3 < 0) {
                        dx = -x3;
                    } else {
                        dx = i3 > 0 ? x3 : 0;
                    }
                }
                if (i4 != velY) {
                    if (i4 < 0) {
                        x3 = -x3;
                    } else if (i4 <= 0) {
                        x3 = 0;
                    }
                } else {
                    x3 = 0;
                }
                if (this.A06.getOverScrollMode() != 2) {
                    this.A06.A1Y(dx, x3);
                }
                if ((dx != 0 || i3 == overscrollX || overScroller.getFinalX() == 0) && (x3 != 0 || i4 == velY || overScroller.getFinalY() == 0)) {
                    overScroller.abortAnimation();
                }
            }
            if (iA1d != 0 || iA1e != 0) {
                C7980FL c7980fl4 = this.A06;
                if (A08[6].length() != 25) {
                    A08[3] = "MhQkdHLAPY6K0mrvY0I8ZqPtgRA1J8Gx";
                    c7980fl4.A1b(iA1d, iA1e);
                } else {
                    A08[6] = "5ZFiatMajPEhKsDar8BqfzNMKoQTJ";
                    c7980fl4.A1b(iA1d, iA1e);
                }
            }
            if (!this.A06.awakenScrollBars()) {
                this.A06.invalidate();
            }
            boolean z2 = (vresult == 0 && velX == 0) || (vresult != 0 && this.A06.A06.A20() && iA1d == vresult) || (velX != 0 && this.A06.A06.A21() && iA1e == velX);
            if (overScroller.isFinished() || (!z2 && !this.A06.A1r(1))) {
                this.A06.setScrollState(0);
                if (C7980FL.A1E) {
                    this.A06.A02.A02();
                }
                this.A06.A1X(1);
            } else {
                A07();
                if (this.A06.A03 != null) {
                    this.A06.A03.A0B(this.A06, vresult, velX);
                }
            }
        }
        if (abstractC737751 != null) {
            if (abstractC737751.A0E()) {
                abstractC737751.A04(0, 0);
            }
            if (!this.A05) {
                abstractC737751.A09();
            }
        }
        A05();
    }
}

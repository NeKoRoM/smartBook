package com.facebook.ads.redexgen.core;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SurfaceHolderCallbackC9192Z9 implements InterfaceC8183Ii, InterfaceC7720Ao, InterfaceC8015Fw, InterfaceC7892De, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01 = {"s1XoKYuOWujOozdgD26BdexE0JndoY0p", "ug", "yyipXdVJL0NW5jruXnuLHtd7HNthnOQs", "Np", "T3S7xgCH4xR7Lhcdh7IaJmLB92LvoGO6", "Lv6Qm0KobCIJpmcapSGTsoPqXtQ8zU", "F4ppLo9DkT8dpVqKTMmIcH3FimXW4jNn", "MKgJM"};
    public final /* synthetic */ C7934Eb A00;

    public SurfaceHolderCallbackC9192Z9(C7934Eb c7934Eb) {
        this.A00 = c7934Eb;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABE(String str, long j3, long j4) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((InterfaceC7720Ao) it.next()).ABE(str, j3, j4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABF(C7749BH c7749bh) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((InterfaceC7720Ao) it.next()).ABF(c7749bh);
        }
        this.A00.A06 = null;
        this.A00.A09 = null;
        this.A00.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABG(C7749BH c7749bh) {
        this.A00.A09 = c7749bh;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((InterfaceC7720Ao) it.next()).ABG(c7749bh);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABH(Format format) {
        this.A00.A06 = format;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((InterfaceC7720Ao) it.next()).ABH(format);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABI(int i3) {
        this.A00.A01 = i3;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((InterfaceC7720Ao) it.next()).ABI(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7720Ao
    public final void ABJ(int i3, long j3, long j4) {
        Iterator it = this.A00.A0I.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[2].charAt(5) != 'd') {
                throw new RuntimeException();
            }
            A01[5] = "pWHwh8J2y";
            if (zHasNext) {
                ((InterfaceC7720Ao) it.next()).ABJ(i3, j3, j4);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8015Fw
    public final void ABg(List<C8011Fs> list) {
        this.A00.A0C = list;
        for (Object obj : this.A00.A0K) {
            String[] strArr = A01;
            if (strArr[6].charAt(15) == strArr[4].charAt(15)) {
                throw new RuntimeException();
            }
            A01[2] = "lmorwd809xRnhQYXqopS36rQVvvPOgfq";
            ((InterfaceC8015Fw) obj).ABg(list);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ABo(int i3, long j3) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((InterfaceC8183Ii) it.next()).ABo(i3, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7892De
    public final void ACl(Metadata metadata) {
        Iterator it = this.A00.A0J.iterator();
        while (it.hasNext()) {
            ((InterfaceC7892De) it.next()).ACl(metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADM(Surface surface) {
        if (this.A00.A03 == surface) {
            Iterator it = this.A00.A0M.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        Iterator it2 = this.A00.A0L.iterator();
        while (it2.hasNext()) {
            ((InterfaceC8183Ii) it2.next()).ADM(surface);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADx(String str, long j3, long j4) {
        for (InterfaceC8183Ii interfaceC8183Ii : this.A00.A0L) {
            String[] strArr = A01;
            if (strArr[6].charAt(15) == strArr[4].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[6] = "98uEWQJnNgSuENriuK2INOdUeiEIyWaZ";
            strArr2[4] = "eHkHjIDMEmUBDLT9VWPNpXXI3kSowk0p";
            interfaceC8183Ii.ADx(str, j3, j4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADy(C7749BH c7749bh) {
        Iterator it = this.A00.A0L.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[2].charAt(5) == 'd') {
                A01[2] = "JrZfHdmFrRR6AyhIh3YYEfnATxgqdiz0";
                if (!zHasNext) {
                    C7934Eb c7934Eb = this.A00;
                    String[] strArr = A01;
                    if (strArr[6].charAt(15) == strArr[4].charAt(15)) {
                        break;
                    }
                    A01[0] = "lOLMdoznQQ3DqAD1wG39jRlc0poGBnju";
                    c7934Eb.A07 = null;
                    this.A00.A0A = null;
                    return;
                }
                InterfaceC8183Ii interfaceC8183Ii = (InterfaceC8183Ii) it.next();
                if (A01[2].charAt(5) != 'd') {
                    break;
                }
                String[] strArr2 = A01;
                strArr2[3] = "VQ";
                strArr2[1] = "Nl";
                interfaceC8183Ii.ADy(c7749bh);
            } else {
                break;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void ADz(C7749BH c7749bh) {
        this.A00.A0A = c7749bh;
        Iterator it = this.A00.A0L.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A01[7] = "IZFKv";
            if (!zHasNext) {
                return;
            }
            Object next = it.next();
            if (A01[0].charAt(24) != '0') {
                A01[2] = "cfU7KdfDtZpXBm3qFW7t619pDkxhYS61";
                ((InterfaceC8183Ii) next).ADz(c7749bh);
            } else {
                A01[5] = "KzmuGXxm";
                ((InterfaceC8183Ii) next).ADz(c7749bh);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void AE3(Format format) {
        this.A00.A07 = format;
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((InterfaceC8183Ii) it.next()).AE3(format);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8183Ii
    public final void AE8(int i3, int i4, int i5, float f3) {
        for (Object obj : this.A00.A0M) {
            if (A01[0].charAt(24) != '0') {
                throw new RuntimeException();
            }
            A01[5] = "XVq90yYfVTt0";
            ((InterfaceC8174IZ) obj).AE8(i3, i4, i5, f3);
        }
        for (Object obj2 : this.A00.A0L) {
            if (A01[2].charAt(5) != 'd') {
                ((InterfaceC8183Ii) obj2).AE8(i3, i4, i5, f3);
            } else {
                A01[0] = "EzBATBLX59597vwh6aXI5FCM0yhDVwG8";
                ((InterfaceC8183Ii) obj2).AE8(i3, i4, i5, f3);
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        this.A00.A0G(new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.A00.A0G(null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.A00.A0G(surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.A00.A0G(null, false);
    }
}

package com.bytedance.sdk.component.p138wN.p140tN.YFl;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements InterfaceC6191Sg, Cloneable {

    /* JADX INFO: renamed from: vc */
    private static volatile InterfaceC6191Sg f64831vc;
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64832Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f64833tN;

    /* JADX INFO: renamed from: wN */
    private File f64834wN;

    public YFl(int i3, long j3, File file) {
        this(i3, j3, i3 != 0, j3 != 0, file);
    }

    public YFl(int i3, long j3, boolean z2, boolean z3, File file) {
        this.YFl = j3;
        this.f64832Sg = i3;
        this.f64833tN = z2;
        this.AlY = z3;
        this.f64834wN = file;
    }

    public static InterfaceC6191Sg DSW() {
        return f64831vc;
    }

    public static InterfaceC6191Sg YFl(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (f64831vc == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(qsH() / 16, 41943040L);
        } else {
            iMin = Math.min(f64831vc.mo57717Sg() / 2, 31457280);
            jMin = Math.min(f64831vc.YFl() / 2, 41943040L);
        }
        return new YFl(Math.max(iMin, 26214400), Math.max(jMin, 20971520L), file);
    }

    public static void YFl(Context context, InterfaceC6191Sg interfaceC6191Sg) {
        if (interfaceC6191Sg != null) {
            f64831vc = interfaceC6191Sg;
        } else {
            f64831vc = YFl(new File(context.getCacheDir(), "image"));
        }
    }

    private static long qsH() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    public boolean AlY() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    /* JADX INFO: renamed from: Sg */
    public int mo57717Sg() {
        return this.f64832Sg;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    public long YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    /* JADX INFO: renamed from: tN */
    public boolean mo57718tN() {
        return this.f64833tN;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo57719vc() {
        return true;
    }

    @Override // com.bytedance.sdk.component.p138wN.InterfaceC6191Sg
    /* JADX INFO: renamed from: wN */
    public File mo57720wN() {
        return this.f64834wN;
    }
}

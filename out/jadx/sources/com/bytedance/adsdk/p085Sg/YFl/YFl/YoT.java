package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.NjR;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes11.dex */
@TargetApi(19)
public class YoT implements InterfaceC5711GA, InterfaceC5717nc {
    private final String AlY;

    /* JADX INFO: renamed from: vc */
    private final NjR f63105vc;
    private final Path YFl = new Path();

    /* JADX INFO: renamed from: Sg */
    private final Path f63103Sg = new Path();

    /* JADX INFO: renamed from: tN */
    private final Path f63104tN = new Path();

    /* JADX INFO: renamed from: wN */
    private final List<InterfaceC5711GA> f63106wN = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.YoT$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C57141 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[NjR.YFl.values().length];
            YFl = iArr;
            try {
                iArr[NjR.YFl.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[NjR.YFl.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[NjR.YFl.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                YFl[NjR.YFl.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                YFl[NjR.YFl.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public YoT(NjR njR) {
        this.AlY = njR.YFl();
        this.f63105vc = njR;
    }

    private void YFl() {
        for (int i3 = 0; i3 < this.f63106wN.size(); i3++) {
            this.f63104tN.addPath(this.f63106wN.get(i3).AlY());
        }
    }

    @TargetApi(19)
    private void YFl(Path.Op op) {
        this.f63103Sg.reset();
        this.YFl.reset();
        for (int size = this.f63106wN.size() - 1; size > 0; size--) {
            InterfaceC5711GA interfaceC5711GA = this.f63106wN.get(size);
            if (interfaceC5711GA instanceof AlY) {
                AlY alY = (AlY) interfaceC5711GA;
                List<InterfaceC5711GA> listM56236Sg = alY.m56236Sg();
                for (int size2 = listM56236Sg.size() - 1; size2 >= 0; size2--) {
                    Path pathAlY = listM56236Sg.get(size2).AlY();
                    pathAlY.transform(alY.m56237tN());
                    this.f63103Sg.addPath(pathAlY);
                }
            } else {
                this.f63103Sg.addPath(interfaceC5711GA.AlY());
            }
        }
        InterfaceC5711GA interfaceC5711GA2 = this.f63106wN.get(0);
        if (interfaceC5711GA2 instanceof AlY) {
            AlY alY2 = (AlY) interfaceC5711GA2;
            List<InterfaceC5711GA> listM56236Sg2 = alY2.m56236Sg();
            for (int i3 = 0; i3 < listM56236Sg2.size(); i3++) {
                Path pathAlY2 = listM56236Sg2.get(i3).AlY();
                pathAlY2.transform(alY2.m56237tN());
                this.YFl.addPath(pathAlY2);
            }
        } else {
            this.YFl.set(interfaceC5711GA2.AlY());
        }
        this.f63104tN.op(this.YFl, this.f63103Sg, op);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        this.f63104tN.reset();
        if (this.f63105vc.m56287tN()) {
            return this.f63104tN;
        }
        int i3 = C57141.YFl[this.f63105vc.m56286Sg().ordinal()];
        if (i3 == 1) {
            YFl();
        } else if (i3 == 2) {
            YFl(Path.Op.UNION);
        } else if (i3 == 3) {
            YFl(Path.Op.REVERSE_DIFFERENCE);
        } else if (i3 == 4) {
            YFl(Path.Op.INTERSECT);
        } else if (i3 == 5) {
            YFl(Path.Op.XOR);
        }
        return this.f63104tN;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < this.f63106wN.size(); i3++) {
            this.f63106wN.get(i3).YFl(list, list2);
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5717nc
    public void YFl(ListIterator<InterfaceC5720tN> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC5720tN interfaceC5720tNPrevious = listIterator.previous();
            if (interfaceC5720tNPrevious instanceof InterfaceC5711GA) {
                this.f63106wN.add((InterfaceC5711GA) interfaceC5720tNPrevious);
                listIterator.remove();
            }
        }
    }
}

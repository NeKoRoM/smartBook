package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.DSW;
import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5797Sg;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.nc */
/* JADX INFO: loaded from: classes.dex */
public class C5809nc implements YFl {

    /* JADX INFO: renamed from: Sg */
    private String f63404Sg;
    private YFl[] YFl;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.adsdk.YFl.p093Sg.YFl.YFl f63405tN;

    public C5809nc(String str) {
        this.f63404Sg = str;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f63404Sg);
        sb.append("(");
        YFl[] yFlArr = this.YFl;
        if (yFlArr != null && yFlArr.length > 0) {
            int i3 = 0;
            while (true) {
                YFl[] yFlArr2 = this.YFl;
                if (i3 >= yFlArr2.length) {
                    break;
                }
                sb.append(yFlArr2[i3].mo56451Sg());
                sb.append(StringUtils.COMMA);
                i3++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5797Sg.METHOD;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        com.bytedance.adsdk.YFl.p093Sg.YFl.YFl yFl = new com.bytedance.adsdk.YFl.p093Sg.YFl.YFl();
        this.f63405tN = yFl;
        yFl.YFl(this.f63404Sg);
        Object[] objArr = new Object[this.YFl.length];
        int i3 = 0;
        while (true) {
            YFl[] yFlArr = this.YFl;
            if (i3 >= yFlArr.length) {
                this.f63405tN.YFl(objArr);
                return DSW.YFl(this.f63404Sg).YFl(map.get("default_key"), objArr);
            }
            YFl yFl2 = yFlArr[i3];
            if (yFl2 != null) {
                objArr[i3] = yFl2.YFl(map);
            }
            i3++;
        }
    }

    public void YFl(YFl[] yFlArr) {
        this.YFl = yFlArr;
    }
}

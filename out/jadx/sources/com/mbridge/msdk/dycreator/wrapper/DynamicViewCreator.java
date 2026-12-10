package com.mbridge.msdk.dycreator.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.dycreator.binding.C16269b;
import com.mbridge.msdk.dycreator.p235a.C16210b;
import com.mbridge.msdk.dycreator.p236b.C16212a;
import com.mbridge.msdk.dycreator.p236b.EnumC16213b;
import com.mbridge.msdk.dycreator.p240e.C16281f;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.viewmodel.MBCommonViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBRewardViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicViewCreator {

    /* JADX INFO: renamed from: a */
    private static volatile DynamicViewCreator f122643a = null;

    /* JADX INFO: renamed from: b */
    private static int f122644b = -201;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C162951 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122645a;

        static {
            int[] iArr = new int[DyAdType.values().length];
            f122645a = iArr;
            try {
                iArr[DyAdType.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122645a[DyAdType.REWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private DynamicViewCreator() {
        C16210b.m111720a().m111724a(C16315c.m112030m().m111984c());
    }

    /* JADX INFO: renamed from: a */
    private View m111864a(Context context, DyOption dyOption) {
        List<String> fileDirs;
        if (dyOption == null || (fileDirs = dyOption.getFileDirs()) == null) {
            return null;
        }
        int i3 = 0;
        ViewGroup viewGroup = null;
        int i4 = 0;
        while (i4 < fileDirs.size()) {
            try {
                if (!TextUtils.isEmpty(fileDirs.get(i4))) {
                    if (i4 == 0) {
                        viewGroup = (ViewGroup) C16281f.m111838a(context).m111840a(fileDirs.get(i4));
                    } else {
                        String str = fileDirs.get(i4);
                        if (context != null && viewGroup != null && !TextUtils.isEmpty(str)) {
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                String string = jSONObject.getString("folder_dir");
                                if (!TextUtils.isEmpty(string)) {
                                    JSONArray jSONArray = new JSONArray(jSONObject.optString("ext_template"));
                                    if (jSONArray.length() != 0) {
                                        int i5 = 0;
                                        while (i5 < jSONArray.length()) {
                                            JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                                            if (jSONObject2 != null) {
                                                View viewM111840a = C16281f.m111838a(context).m111840a(string + File.separator + jSONObject2.optString("name"));
                                                if (viewM111840a != null) {
                                                    JSONObject jSONObject3 = jSONObject2.getJSONObject(TtmlNode.TAG_LAYOUT);
                                                    if (jSONObject3 != null) {
                                                        try {
                                                            String strOptString = jSONObject3.optString("parent_id");
                                                            ViewGroup viewGroup2 = !TextUtils.isEmpty(strOptString) ? (ViewGroup) C16281f.m111838a(context).m111839a(viewGroup, strOptString) : viewGroup;
                                                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                                                            if (layoutParams != null) {
                                                                String strOptString2 = jSONObject3.optString("below", "");
                                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                                    layoutParams.addRule(3, strOptString2.hashCode());
                                                                }
                                                                String strOptString3 = jSONObject3.optString("left_of", "");
                                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                                    layoutParams.addRule(i3, strOptString3.hashCode());
                                                                }
                                                                String strOptString4 = jSONObject3.optString("right_of", "");
                                                                if (!TextUtils.isEmpty(strOptString4)) {
                                                                    layoutParams.addRule(1, strOptString4.hashCode());
                                                                }
                                                                int iOptInt = jSONObject3.optInt("index", -2);
                                                                int iOptInt2 = jSONObject3.optInt("visibility", -1);
                                                                if (iOptInt2 != -1) {
                                                                    viewM111840a.setVisibility(iOptInt2);
                                                                }
                                                                if (iOptInt != -2) {
                                                                    viewGroup2.addView(viewM111840a, iOptInt, layoutParams);
                                                                } else {
                                                                    viewGroup2.addView(viewM111840a, layoutParams);
                                                                }
                                                            }
                                                        } catch (Exception e3) {
                                                            C16489af.m112967b("DynamicViewCreator", e3.getMessage());
                                                        }
                                                    } else {
                                                        viewGroup.addView(viewM111840a, 3);
                                                    }
                                                }
                                            }
                                            i5++;
                                            i3 = 0;
                                        }
                                    }
                                }
                            } catch (Exception e4) {
                                C16489af.m112967b("DynamicViewCreator", e4.getMessage());
                            }
                        }
                    }
                }
                i4++;
                i3 = 0;
            } catch (Exception e5) {
                C16489af.m112967b("DynamicViewCreator", e5.getMessage());
            }
        }
        return viewGroup;
    }

    public static DynamicViewCreator getInstance() {
        if (f122643a == null) {
            synchronized (DynamicViewCreator.class) {
                try {
                    if (f122643a == null) {
                        f122643a = new DynamicViewCreator();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122643a;
    }

    public View createDynamicView(DyOption dyOption) {
        Context contextM111984c;
        if (dyOption == null || (contextM111984c = C16315c.m112030m().m111984c()) == null) {
            return null;
        }
        return m111864a(contextM111984c, dyOption);
    }

    public void createDynamicView(DyOption dyOption, DynamicViewBackListener dynamicViewBackListener) {
        boolean z2;
        BaseViewModel mBSplashViewVModel;
        BaseViewModel mBCommonViewVModel;
        if (dyOption == null) {
            dynamicViewBackListener.viewCreateFail(new C16212a(EnumC16213b.NOT_FOUND_DYNAMIC_OPTION));
            return;
        }
        if (dynamicViewBackListener == null) {
            return;
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c == null) {
            dynamicViewBackListener.viewCreateFail(new C16212a(EnumC16213b.NOT_FOUND_CONTEXT));
            return;
        }
        boolean z3 = false;
        if (dyOption.getCampaignEx() == null) {
            dynamicViewBackListener.viewCreateFail(new C16212a(EnumC16213b.NOT_FOUND_CAMPAIGN));
            z2 = false;
        } else {
            z2 = true;
        }
        if (dyOption.getFile() != null || dyOption.getFileDirs() == null) {
            z3 = z2;
        } else {
            dynamicViewBackListener.viewCreateFail(new C16212a(EnumC16213b.BIND_DATA_FILE_OR_DIR));
        }
        if (z3) {
            try {
                View viewM111864a = m111864a(contextM111984c, dyOption);
                if (viewM111864a == null) {
                    dynamicViewBackListener.viewCreateFail(new C16212a(EnumC16213b.FILE_CREATE_VIEW_FILE));
                    return;
                }
                int i3 = C162951.f122645a[dyOption.getDyAdType().ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        mBCommonViewVModel = new MBCommonViewVModel();
                    } else {
                        mBSplashViewVModel = new MBRewardViewVModel(dyOption);
                    }
                    mBCommonViewVModel.setDynamicViewBackListener(dynamicViewBackListener);
                    C16269b.m111786a().m111794a(mBCommonViewVModel);
                    mBCommonViewVModel.setModelDataAndBind();
                    dynamicViewBackListener.viewCreatedSuccess(viewM111864a);
                }
                mBSplashViewVModel = new MBSplashViewVModel(dyOption);
                mBCommonViewVModel = mBSplashViewVModel;
                mBCommonViewVModel.setDynamicViewBackListener(dynamicViewBackListener);
                C16269b.m111786a().m111794a(mBCommonViewVModel);
                mBCommonViewVModel.setModelDataAndBind();
                dynamicViewBackListener.viewCreatedSuccess(viewM111864a);
            } catch (Exception e3) {
                C16489af.m112967b("DynamicViewCreator", e3.getMessage());
                dynamicViewBackListener.viewCreateFail(new C16212a(f122644b, e3.getMessage()));
            }
        }
    }
}

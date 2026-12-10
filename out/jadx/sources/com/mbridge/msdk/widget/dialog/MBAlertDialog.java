package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class MBAlertDialog extends Dialog {

    /* JADX INFO: renamed from: a */
    private Button f127267a;

    /* JADX INFO: renamed from: b */
    private Button f127268b;

    /* JADX INFO: renamed from: c */
    private TextView f127269c;

    /* JADX INFO: renamed from: d */
    private InterfaceC17541a f127270d;

    /* JADX INFO: renamed from: e */
    private TextView f127271e;

    public MBAlertDialog(Context context, final InterfaceC17541a interfaceC17541a) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(C16526x.m113181a(context, "mbridge_cm_alertview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        this.f127270d = interfaceC17541a;
        if (viewInflate != null) {
            setContentView(viewInflate);
            try {
                this.f127271e = (TextView) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e3) {
                C16489af.m112964a("MBAlertDialog", e3.getMessage());
            }
            try {
                this.f127269c = (TextView) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f127268b = (Button) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.f127267a = (Button) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_cancel_button", "id"));
            } catch (Exception e4) {
                C16489af.m112964a("MBAlertDialog", e4.getMessage());
            }
        }
        Button button = this.f127267a;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBAlertDialog.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InterfaceC17541a interfaceC17541a2 = interfaceC17541a;
                    if (interfaceC17541a2 != null) {
                        interfaceC17541a2.mo112080a();
                    }
                    MBAlertDialog.this.cancel();
                    MBAlertDialog.this.clear();
                }
            });
        }
        Button button2 = this.f127268b;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBAlertDialog.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InterfaceC17541a interfaceC17541a2 = interfaceC17541a;
                    if (interfaceC17541a2 != null) {
                        interfaceC17541a2.mo112081b();
                    }
                    MBAlertDialog.this.cancel();
                    MBAlertDialog.this.clear();
                }
            });
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    /* JADX INFO: renamed from: a */
    private void m116031a(String str, String str2, String str3, String str4) {
        setTitle(str);
        setContent(str2);
        setConfirmText(str3);
        setCancelText(str4);
    }

    public void clear() {
        if (this.f127270d != null) {
            this.f127270d = null;
        }
    }

    public InterfaceC17541a getListener() {
        return this.f127270d;
    }

    public void hideNavigationBar(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            int i3 = Build.VERSION.SDK_INT;
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(4098);
            if (i3 >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    public void makeDownloadAlert(String str) {
    }

    public void makeIVAlertView(int i3, String str) {
        try {
            String string = C16497an.m113093a(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            String string2 = C16497an.m113093a(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            String string3 = C16497an.m113093a(getContext(), "MBridge_CancelText" + str, "").toString();
            String string4 = C16497an.m113093a(getContext(), "MBridge_ConfirmText" + str, "").toString();
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                String language = Locale.getDefault().getLanguage();
                if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                    setTitle(i3 == C16393a.f123060H ? "Confirm" : "Tips");
                    setContent(i3 == C16393a.f123060H ? "If you choose to continue, you will receive a reward after the end. Confirm closed?" : "If you choose to continue, you will receive a reward after the end. Whether to continue?");
                    setConfirmText(i3 == C16393a.f123060H ? "Close" : "Cancel");
                    setCancelText("Continue");
                } else {
                    setTitle(i3 == C16393a.f123060H ? "确认关闭？" : "提示");
                    setContent(i3 == C16393a.f123060H ? "如果你选择继续，结束后将会获得奖励。确认关闭吗？" : "如果你选择继续，结束后将会获得奖励。是否继续？");
                    setConfirmText(i3 == C16393a.f123060H ? "确认关闭" : "取消");
                    setCancelText("继续");
                }
            } else {
                m116031a(string, string2, string3, string4);
            }
        } catch (Exception e3) {
            C16489af.m112964a("MBAlertDialog", e3.getMessage());
        }
    }

    public void makeInsAlert(String str) {
    }

    public void makePlayableAlertView() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b != null) {
            m116031a(c16180gM111490b.m111391z(), c16180gM111490b.m111387x(), c16180gM111490b.m111389y(), c16180gM111490b.m111383v());
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            setTitle("Confirm to close? ");
            setContent("You will not be rewarded after closing the window");
            setConfirmText("Close it");
            setCancelText("Continue");
            return;
        }
        setTitle("确认关闭？");
        setContent("关闭后您将不会获得任何奖励噢~ ");
        setConfirmText("确认关闭");
        setCancelText("继续试玩");
    }

    public void makeRVAlertView(String str) {
        try {
            String string = C16497an.m113093a(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            String string2 = C16497an.m113093a(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            String string3 = C16497an.m113093a(getContext(), "MBridge_CancelText" + str, "").toString();
            String string4 = C16497an.m113093a(getContext(), "MBridge_ConfirmText" + str, "").toString();
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                if (c16180gM111490b != null) {
                    m116031a(c16180gM111490b.m111391z(), c16180gM111490b.m111387x(), c16180gM111490b.m111389y(), c16180gM111490b.m111385w());
                    return;
                }
                String language = Locale.getDefault().getLanguage();
                if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                    setTitle("Confirm to close? ");
                    setContent("You will not be rewarded after closing the window");
                    setConfirmText("Close it");
                    setCancelText("Continue");
                    return;
                }
                setTitle("确认关闭？");
                setContent("关闭后您将不会获得任何奖励噢~ ");
                setConfirmText("确认关闭");
                setCancelText("继续观看");
                return;
            }
            String language2 = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(string)) {
                if (c16180gM111490b != null) {
                    string = c16180gM111490b.m111391z();
                } else if (TextUtils.isEmpty(language2) || !language2.equals("zh")) {
                    setTitle("Confirm to close? ");
                } else {
                    setTitle("确认关闭？");
                }
            }
            if (TextUtils.isEmpty(string2)) {
                if (c16180gM111490b != null) {
                    string2 = c16180gM111490b.m111387x();
                } else if (TextUtils.isEmpty(language2) || !language2.equals("zh")) {
                    setContent("You will not be rewarded after closing the window");
                } else {
                    setContent("关闭后您将不会获得任何奖励噢~ ");
                }
            }
            if (TextUtils.isEmpty(string4)) {
                if (c16180gM111490b != null) {
                    string4 = c16180gM111490b.m111389y();
                } else if (TextUtils.isEmpty(language2) || !language2.equals("zh")) {
                    setConfirmText("Close it");
                } else {
                    setConfirmText("确认关闭");
                }
            }
            if (TextUtils.isEmpty(string3)) {
                if (c16180gM111490b != null) {
                    string3 = c16180gM111490b.m111385w();
                } else if (TextUtils.isEmpty(language2) || !language2.equals("zh")) {
                    setCancelText("Continue");
                } else {
                    setCancelText("继续观看");
                }
            }
            m116031a(string, string2, string4, string3);
        } catch (Exception e3) {
            C16489af.m112964a("MBAlertDialog", e3.getMessage());
        }
    }

    public void onlyShow() {
        super.show();
    }

    public void setCancelText(String str) {
        Button button = this.f127267a;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setConfirmText(String str) {
        Button button = this.f127268b;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setContent(String str) {
        TextView textView = this.f127269c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f127271e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        try {
            getWindow().setFlags(8, 8);
            super.show();
            hideNavigationBar(getWindow());
            getWindow().clearFlags(8);
        } catch (Exception e3) {
            C16489af.m112967b("MBAlertDialog", e3.getMessage());
            super.show();
        }
    }
}

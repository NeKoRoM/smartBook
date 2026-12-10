package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class MBFeedBackDialog extends Dialog {

    /* JADX INFO: renamed from: a */
    private Button f127276a;

    /* JADX INFO: renamed from: b */
    private Button f127277b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f127278c;

    /* JADX INFO: renamed from: d */
    private InterfaceC17541a f127279d;

    /* JADX INFO: renamed from: e */
    private Button f127280e;

    /* JADX INFO: renamed from: f */
    private TextView f127281f;

    /* JADX INFO: renamed from: g */
    private int f127282g;

    /* JADX INFO: renamed from: h */
    private int f127283h;

    public MBFeedBackDialog(Context context, InterfaceC17541a interfaceC17541a) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(C16526x.m113181a(context, "mbridge_cm_feedbackview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        setDialogWidthAndHeight(0.5f, 0.8f);
        this.f127279d = interfaceC17541a;
        if (viewInflate != null) {
            setContentView(viewInflate);
            try {
                this.f127281f = (TextView) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e3) {
                C16489af.m112964a("MBAlertDialog", e3.getMessage());
            }
            try {
                this.f127278c = (LinearLayout) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f127277b = (Button) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.f127276a = (Button) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_cancel_button", "id"));
                this.f127280e = (Button) viewInflate.findViewById(C16526x.m113181a(context, "mbridge_video_common_alertview_private_action_button", "id"));
            } catch (Exception e4) {
                C16489af.m112964a("MBAlertDialog", e4.getMessage());
            }
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        Button button = this.f127276a;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.f127279d != null) {
                        MBFeedBackDialog.this.f127279d.mo112080a();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        Button button2 = this.f127277b;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.f127279d != null) {
                        MBFeedBackDialog.this.f127279d.mo112081b();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        Button button3 = this.f127280e;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBFeedBackDialog.this.dismiss();
                    if (MBFeedBackDialog.this.f127279d != null) {
                        MBFeedBackDialog.this.f127279d.mo112082c();
                    }
                }
            });
        }
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                if (MBFeedBackDialog.this.f127279d != null) {
                    MBFeedBackDialog.this.f127279d.mo112081b();
                }
            }
        });
    }

    public static boolean isScreenOrientationPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public void clear() {
        if (this.f127279d != null) {
            this.f127279d = null;
        }
    }

    public InterfaceC17541a getListener() {
        return this.f127279d;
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

    public void setCancelButtonClickable(boolean z2) {
        Button button = this.f127276a;
        if (button != null) {
            button.setClickable(z2);
            if (z2) {
                this.f127276a.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", C16315c.m112030m().m111993g()));
                this.f127276a.setAlpha(1.0f);
            } else {
                this.f127276a.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", C16315c.m112030m().m111993g()));
                this.f127276a.setAlpha(0.4f);
            }
        }
    }

    public void setCancelText(String str) {
        Button button = this.f127276a;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setConfirmText(String str) {
    }

    public void setContent(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.f127278c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 16.0f);
            layoutParams.rightMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 16.0f);
            layoutParams.topMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 3.0f);
            layoutParams.bottomMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 3.0f);
            this.f127278c.addView(viewGroup, layoutParams);
        }
    }

    public void setDialogWidthAndHeight(float f3, float f4) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (!isScreenOrientationPortrait(getContext())) {
            this.f127283h = displayMetrics.heightPixels;
            this.f127282g = displayMetrics.widthPixels;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = (int) (this.f127282g * f3);
            attributes.height = -1;
            attributes.gravity = 17;
            getWindow().setAttributes(attributes);
            return;
        }
        this.f127283h = displayMetrics.widthPixels;
        this.f127282g = displayMetrics.heightPixels;
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        int i3 = (int) (this.f127282g * f4);
        attributes2.width = -1;
        attributes2.height = i3;
        attributes2.gravity = 80;
        getWindow().setAttributes(attributes2);
    }

    public void setListener(InterfaceC17541a interfaceC17541a) {
        this.f127279d = interfaceC17541a;
    }

    public void setPrivacyText(String str) {
        Button button = this.f127280e;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f127281f;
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

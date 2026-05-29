package com.dtf.wish.api;

import com.dtf.face.api.IDTWish;
import com.dtf.face.config.WishConfig;
import java.util.List;

/* loaded from: classes.dex */
public interface IDTWishFragment extends IDTWish {

    public interface IWishCallBack {
        boolean endRecordWish();

        boolean startRecordWish();
    }

    public static class Item {
        private String answerTitle;
        private String answerType;
        private String question;
        private int time;

        public Item() {
        }

        public Item(String str, String str2, int i) {
            this.question = str;
            this.answerTitle = str2;
            this.time = i;
        }

        public String getAnswerTitle() {
            return this.answerTitle;
        }

        public String getAnswerType() {
            return this.answerType;
        }

        public String getQuestion() {
            return this.question;
        }

        public int getTime() {
            return this.time;
        }

        public Item setAnswerTitle(String str) {
            this.answerTitle = str;
            return this;
        }

        public Item setAnswerType(String str) {
            this.answerType = str;
            return this;
        }

        public Item setQuestion(String str) {
            this.question = str;
            return this;
        }

        public Item setTime(int i) {
            this.time = i;
            return this;
        }
    }

    public static class Wish {
        private List<Item> content;
        private WishMode wishMode;
        private String wishTitle;

        public List<Item> getContent() {
            return this.content;
        }

        public WishMode getWishMode() {
            return this.wishMode;
        }

        public String getWishTitle() {
            return this.wishTitle;
        }

        public Wish setContent(List<Item> list) {
            this.content = list;
            return this;
        }

        public Wish setWishMode(WishMode wishMode) {
            this.wishMode = wishMode;
            return this;
        }

        public Wish setWishTitle(String str) {
            this.wishTitle = str;
            return this;
        }
    }

    public static class WishContent {
        private List<Wish> wishes;

        public List<Wish> getWishes() {
            return this.wishes;
        }

        public WishContent setWishes(List<Wish> list) {
            this.wishes = list;
            return this;
        }
    }

    public enum WishMode {
        FOLLOW_READ_MODE { // from class: com.dtf.wish.api.IDTWishFragment.WishMode.1
            @Override // com.dtf.wish.api.IDTWishFragment.WishMode
            public String getType() {
                return WishConfig.WISH_MODE_READ;
            }
        },
        QA_MODE { // from class: com.dtf.wish.api.IDTWishFragment.WishMode.2
            @Override // com.dtf.wish.api.IDTWishFragment.WishMode
            public String getType() {
                return WishConfig.WISH_MODE_QA;
            }
        },
        CODE_MODE { // from class: com.dtf.wish.api.IDTWishFragment.WishMode.3
            @Override // com.dtf.wish.api.IDTWishFragment.WishMode
            public String getType() {
                return WishConfig.WISH_MODE_CODE;
            }
        },
        REGISTER_MODE { // from class: com.dtf.wish.api.IDTWishFragment.WishMode.4
            @Override // com.dtf.wish.api.IDTWishFragment.WishMode
            public String getType() {
                return WishConfig.WISH_MODE_REGISTER;
            }
        };

        public abstract String getType();
    }

    void onWishContentUpdate(WishContent wishContent);

    void onWishItemCompleted(int i);

    void onWishItemReset();

    void onWishItemVerify(int i);

    void onWishStatusDisable();

    void onWishStatusEnable();

    void onWishVerify(int i);

    void setWishTriggerCallBack(IWishCallBack iWishCallBack);
}

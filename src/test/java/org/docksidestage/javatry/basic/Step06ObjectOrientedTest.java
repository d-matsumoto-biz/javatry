/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.javatry.basic;

import org.docksidestage.bizfw.basic.buyticket.Ticket;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth;
import org.docksidestage.bizfw.basic.buyticket.constants.TicketType;
import org.docksidestage.bizfw.basic.objanimal.Animal;
import org.docksidestage.bizfw.basic.objanimal.BarkedSound;
import org.docksidestage.bizfw.basic.objanimal.Cat;
import org.docksidestage.bizfw.basic.objanimal.Dog;
import org.docksidestage.bizfw.basic.objanimal.Zombie;
import org.docksidestage.bizfw.basic.objanimal.Cow;
import org.docksidestage.bizfw.basic.objanimal.loud.AlarmClock;
import org.docksidestage.bizfw.basic.objanimal.loud.Loudable;
import org.docksidestage.bizfw.basic.objanimal.runner.FastRunner;
import org.docksidestage.unit.PlainTestCase;

/**
 * The test of object-oriented. <br>
 * Operate exercise as javadoc. If it's question style, write your answer before test execution. <br>
 * (javadocの通りにエクササイズを実施。質問形式の場合はテストを実行する前に考えて答えを書いてみましょう)
 * @author jflute
 * @author your_name_here
 */
public class Step06ObjectOrientedTest extends PlainTestCase {

    // ===================================================================================
    //                                                                        About Object
    //                                                                        ============
    // -----------------------------------------------------
    //                                        Against Object
    //                                        --------------
    /**
     * Fix several mistakes (except simulation) in buying one-day passport and in-park process. <br>
     * (OneDayPassportを買って InPark する処理の中で、(simulationを除いて)間違いがいくつかあるので修正しましょう)
     */
    public void test_objectOriented_aboutObject_againstObject() {
        //
        // [ticket booth info]
        //
        // simulation: actually these variables should be more wide scope
        int oneDayPrice = 7400;
        int quantity = 10;
        Integer salesProceeds = null;

        //
        // [buy one-day passport]
        //
        // simulation: actually this money should be from customer
        int handedMoney = 10000;
        if (quantity <= 0) {
            throw new IllegalStateException("Sold out");
        }
        if (handedMoney < oneDayPrice) {
            throw new IllegalStateException("Short money: handedMoney=" + handedMoney);
        }
        --quantity;
        salesProceeds = oneDayPrice;

        // done matsumoto 間違い、ここからあと２個ある by jflute (2026/10/27)
        //
        // [ticket info]
        //
        // simulation: actually these variables should be more wide scope
        int displayPrice = oneDayPrice;
        boolean alreadyIn = false;

        // other processes here...
        // ...
        // ...

        //
        // [do in park now!!!]
        //
        // simulation: actually this process should be called by other trigger
        if (alreadyIn) {
            throw new IllegalStateException("Already in park by this ticket: displayPrice=" + displayPrice);
        }
        alreadyIn = true;

        // done jflute 次回以降どこかで、引数多いメソッド話 (2026/10/27)
        // #1on1: 引数多いメソッド話 (2026/11/18)
        // まず、そもそもこういう間違えやすいメソッドを作らないよう努力する。
        // その手段の一つが、オブジェクト利用。
        // あとは引数の順番の調整とか、JavaDoc丁寧に書いて引数を目立たせる。
        // など、作り手として呼び出し側がミスしないような工夫をする。
        // 
        // 一方で、呼ばなきゃいけない時。
        // まず時間掛ける。指差し確認する。
        // ここぞってときに時間掛けて指差し確認して間違い(凡ミス)がないか確認することが大事。
        // 理想としては、指差し確認が必要な場面だけ指差し確認をする、ってできたら良い。
        // 指差し確認が必要な場面==間違えやすい場面、を知るためには経験が必要。
        // 体験と経験の違い。体験したら深堀りして経験にしてほしい。
        // 失敗しそうだった体験を失敗体験にして、経験にできたら効率よい。
        // あと、人の体験も経験に。(疑似体験)
        // ものづくりスキル。
        //
        // [final process]
        //
        saveBuyingHistory(quantity, salesProceeds ,displayPrice , alreadyIn);
    }

    private void saveBuyingHistory(int quantity, Integer salesProceeds, int displayPrice, boolean alreadyIn) {
        if (alreadyIn) {
            // simulation: only logging here (normally e.g. DB insert)
            showTicketBooth(quantity, salesProceeds);
            showYourTicket(displayPrice, alreadyIn);
        }
    }

    private void showTicketBooth(int quantity, Integer salesProceeds) {
        log("Ticket Booth: quantity={}, salesProceeds={}", quantity, salesProceeds);
    }

    private void showYourTicket(int displayPrice, boolean alreadyIn) {
        log("Ticket: displayPrice={}, alreadyIn={}", displayPrice, alreadyIn);
    }

    // -----------------------------------------------------
    //                                          Using Object
    //                                          ------------
    /**
     * Read (analyze) this code and compare with the previous test method, and think "what is object?". <br>
     * (このコードを読んで(分析して)、一つ前のテストメソッドと比べて、「オブジェクトとは何か？」を考えてみましょう)
     */
    public void test_objectOriented_aboutObject_usingObject() {
        //
        // [ticket booth info]
        //
        TicketBooth booth = new TicketBooth();

        // *booth has these properties:
        //int oneDayPrice = 7400;
        //int quantity = 10;
        //Integer salesProceeds = null;

        //
        // [buy one-day passport]
        //
        // if step05 has been finished, you can use this code by jflute (2019/06/15)
        //Ticket ticket = booth.buyOneDayPassport(10000);
        booth.buyOneDayPassport(10000); // as temporary, remove if you finished step05
        Ticket ticket = new Ticket(TicketType.ONE_DAY); // also here

        // *buyOneDayPassport() has this process:
        //if (quantity <= 0) {
        //    throw new TicketSoldOutException("Sold out");
        //}
        //if (handedMoney < oneDayPrice) {
        //    throw new TicketShortMoneyException("Short money: handedMoney=" + handedMoney);
        //}
        //--quantity;
        //salesProceeds = handedMoney;

        // *ticket has these properties:
        //int displayPrice = oneDayPrice;
        //boolean alreadyIn = false;

        // other processes here...
        // ...
        // ...

        //
        // [do in park now!!!]
        //
        ticket.doInPark();

        // *doInPark() has this process:
        //if (alreadyIn) {
        //    throw new IllegalStateException("Already in park by this ticket: displayPrice=" + displayPrice);
        //}
        //alreadyIn = true;

        //
        // [final process]
        //
        saveBuyingHistory(booth, ticket);
    }

    private void saveBuyingHistory(TicketBooth booth, Ticket ticket) {
        if (ticket.isAlreadyIn()) {
            // only logging here (normally e.g. DB insert)
            doShowTicketBooth(booth, ticket);
            doShowYourTicket(ticket);
        }
    }

    private void doShowTicketBooth(TicketBooth booth, Ticket ticket) {
        log("Ticket Booth: quantity={}, salesProceeds={}", booth.getQuantity(ticket.getTicketType()), booth.getSalesProceeds());
    }

    private void doShowYourTicket(Ticket ticket) {
        log("Your Ticket: displayPrice={}, alreadyIn={}", ticket.getDisplayPrice(), ticket.isAlreadyIn());
    }

    // write your memo here:
    // _/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/
    // what is object?
    //データと振る舞いをコード内に散らすことなく１箇所にまとめて管理できる。
    // 呼び出す側はオブジェクトのできることを知っていれば具体的な処理まで考えないで済む
    // _/_/_/_/_/_/_/_/_/_/
    // #1on1: データと振る舞いのまとまりの前に「データ同士の業務的なまとまり」を考えるのも大事 (2026/10/27)
    // データ同士の業務的なまとまりが正しいか？ここが崩れるとおかしなクラスになりがち。
    // (そのまとまりがうまくいけば、振る舞いをつけるのはそこまで難しくない)

    // done jflute 次回1on1ここから (2026/10/27)
    // done jflute もっかい次回1on1ここから (2026/11/18)
    // ===================================================================================
    //                                                              Polymorphism Beginning
    //                                                              ======================
    // #1on1: ポリモーフィズム (2026/12/10)
    // 多態性、多相性と言われるもの。
    /**
     * What string is sea and land variable at the method end? <br>
     * (メソッド終了時の変数 sea, land の中身は？)
     */
    public void test_objectOriented_polymorphism_1st_concreteOnly() {
        Dog dog = new Dog();
        BarkedSound sound = dog.bark(); // BarkedSound　は吠えた時のワードを保持するためのイミュータブルなクラス HitPointが-3される
        String sea = sound.getBarkWord();
        log(sea); // your answer? => wan
        int land = dog.getHitPoint();
        log(land); // your answer? => 7
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_2nd_asAbstract() {
        Animal animal = new Dog();
        // --- ↑はDog依存 ↓はDogに依存していない
        // 具体的な具象物に依存していない。抽象的な動物という概念にしか依存していない。
        BarkedSound sound = animal.bark();
        String sea = sound.getBarkWord();
        log(sea); // your answer? => wan
        int land = animal.getHitPoint();
        log(land); // your answer? => 7
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_3rd_fromMethod() {
        Animal animal = createAnyAnimal(); //犬
        BarkedSound sound = animal.bark(); // HitPointが-3
        String sea = sound.getBarkWord(); // wan
        log(sea); // your answer? =>  wan
        int land = animal.getHitPoint();
        log(land); // your answer? =>  7
    }

    private Animal createAnyAnimal() {
        return new Dog(); //新しく作られたインスタンスを返している
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_4th_toMethod() {
        Dog dog = new Dog();
        doAnimalSeaLand_for_4th(dog);
    }

    private void doAnimalSeaLand_for_4th(Animal animal) {
        BarkedSound sound = animal.bark();
        String sea = sound.getBarkWord();
        log(sea); // your answer? => wan
        int land = animal.getHitPoint();
        log(land); // your answer? => 7
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_5th_overrideWithSuper() {
        Animal animal = new Cat();
        BarkedSound sound = animal.bark();
        String sea = sound.getBarkWord();
        log(sea); // your answer? => nya-
        int land = animal.getHitPoint();
        log(land); // your answer? => 5 行動した際のHitPointが偶数だったらもう一個消費する
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_6th_overriddenWithoutSuper() {
        Animal animal = new Zombie();
        BarkedSound sound = animal.bark();//ゾンビは行動してもヒットポイントが減らない
        String sea = sound.getBarkWord();
        log(sea); // your answer? => uooo
        int land = animal.getHitPoint();
        log(land); // your answer? => -1
    }

    /**
     * What is happy if you can assign Dog or Cat instance to Animal variable? <br>
     * (Animal型の変数に、DogやCatなどのインスタンスを代入できると何が嬉しいのでしょう？)
     */
    public void test_objectOriented_polymorphism_7th_whatishappy() {
        // write your memo here:
        // _/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/
        // what is happy?
        // animalはAnimal型の変数のため、AnimalをextendsしたクラスであればAnimalでできることは呼び出すことができ、
        // DogやCat側で、Animalのメソッドをオーバーライドできる
        // _/_/_/_/_/_/_/_/_/_/
        // #1on1: コードを見ながらポリモーフィズムを体験 (2026/12/10)
        // 抽象概念で、具象のインスタンスを取り扱うことができる。
        // e.g. Repositoryという抽象クラスがあって、DBRepoとRedisRepoで差し替えるみたいな。
        // 呼び出し側が具象に依存しないようにする方が影響範囲が少なくなって便利。
        // (相手をあまり知らないほうが良い)
        // 日常でポリモーフィズムはたくさん使って役に立ってる。
        // なので、プログラム上でも同じようにポリモーフィズムをしたい。
    }

    // ===================================================================================
    //                                                              Polymorphism Interface
    //                                                              ======================
    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_interface_dispatch() {
        Loudable loudable = new Zombie();
        String sea = loudable.soundLoudly();// AnimalがLoudableをimplementsしていてAnimal側でbark().getBarkWord()が実装されている
        log(sea); // your answer? => uooo
        String land = ((Zombie) loudable).bark().getBarkWord();//Zonbie型に変えて呼び出してる
        log(land); // your answer? => uooo
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_interface_hierarchy() {
        Loudable loudable = new AlarmClock();
        String sea = loudable.soundLoudly();
        log(sea); // your answer? => jiri jiri jiri---
        boolean land = loudable instanceof Animal;// Animalの型はとってないからFalse
        log(land); // your answer? => false
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_objectOriented_polymorphism_interface_partImpl() {
        Animal seaAnimal = new Cat();
        Animal landAnimal = new Zombie();
        boolean sea = seaAnimal instanceof FastRunner; //runが実装されているか否か(FastRunnerをimplしてるかどうか) true
        log(sea); // your answer? => true
        boolean land = landAnimal instanceof FastRunner;//false
        log(land); // your answer? => false
    }

    /**
     * Make Dog class implement FastRunner interface. (the method implementation is same as Cat class) <br>
     * (DogもFastRunnerインターフェースをimplementsしてみましょう (メソッドの実装はCatと同じで))
     */
    public void test_objectOriented_polymorphism_interface_runnerImpl() {
        // your confirmation code here
        Animal dog = new Dog();
        log(dog instanceof FastRunner);
    }

    /**
     * What is difference as concept between abstract class and interface? <br>
     * (抽象クラスとインターフェースの概念的な違いはなんでしょう？)
     */
    public void test_objectOriented_polymorphism_interface_whatisdifference() {
        // write your memo here:
        // _/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/
        // what is difference?
        // 抽象クラスは共通の状態や処理をまとめるもの。共通の状態や処理を持たせ、種類ごとに異なる部分をサブクラスに任せる。
        // インターフェースは、そのインターフェースを継承したクラスが提供する役割や能力をあらかじめ決めておく。
        // 継承関係が異なるクラスでも、同じインターフェースを通して共通の操作で扱える。
        // _/_/_/_/_/_/_/_/_/_/
        // #1on1: オブジェクト指向とインターフェース (2026/12/10)
        // まず別概念。
        // インターフェースは身近にあふれている。
        // オブジェクト指向の考え方とインターフェースの考え方がJavaで同居。
        //
        // 互いに独立した考え方なので、考え方がかぶるところもある。
        // なので、両方ともポリモーフィズムの考え方を持っている。
        // Javaだと、オブジェクト指向でのポリモーフィズムもできるし、
        // インターフェースでのポリモーフィズムもできる。
        // (厳密にはポリモーフィズムはオブジェクト指向寄りな用語ではあるけど)
        //
        // [コンセプト]
        // オブジェクト指向: ものを中心にした考え方 e.g. 動物とは何か？犬とは何か？
        // インターフェース: 誰かから呼ばれること前提の考え方 (呼ばれ方の考え方)
        //
        // これがJavaで同居している。
        //
        // [命名の仕方]
        // オブジェクト指向: 概念の名前
        // インターフェース: 機能的な名前
        //
        // [Javaでの取り入れられ方]
        // オブジェクト指向: 多重継承が制限されている (Petを継承できない)
        // インターフェース: 多重implementsができる
        //
        // インターフェースであれば、多重実装継承はできない。
        // ただ、多重ポリモーフィズムはできる。
        //
        // $とりあえずこうやってみたよに見えるかも
        // yes, なのでPetインターフェースを作ってお茶を濁す。
        // Petの共有実装は、PetLogicとか別にクラスで切り出して再利用する。
        // 再利用の仕方は選択肢がある。継承だけ再利用ではない。
        // たしかにそういうひずみみたいなのは若干出がち。
        // だけど、多重実装継承のようなカオスは避けることができているのかも。
        //
        // 他の言語だと、このバランスが違ったり表現方法が違ったりするので、
        // これをベースに他の言語の多重継承的な部分を見てみると比較できておもしろい。
    }

    // TODO jflute 次回1on1ここから (2026/12/10)
    // ===================================================================================
    //                                                                 Polymorphism Making
    //                                                                 ===================
    /**
     * Make concrete class of Animal, which is not FastRunner, in "objanimal" package. (implementation is as you like) <br>
     * (FastRunnerではないAnimalクラスのコンクリートクラスをobjanimalパッケージに作成しましょう (実装はお好きなように))
     */
    public void test_objectOriented_polymorphism_makeConcrete() {
        // your confirmation code here
        Cow cow = new Cow();
        log(cow.bark().getBarkWord()); // moo
        log(cow instanceof FastRunner); // false

    }

    /**
     * Make interface implemented by part of Animal concrete class in new package under "objanimal" package. (implementation is as you like) <br>
     * (Animalクラスの一部のコンクリートクラスだけがimplementsするインターフェースをobjanimal配下の新しいパッケージに作成しましょう (実装はお好きなように))
     */
    public void test_objectOriented_polymorphism_makeInterface() {
        // your confirmation code here
        Cow cow = new Cow();
        log(cow.bark().getBarkWord()); // moo
        log(cow.ride());
    }

    // ===================================================================================
    //                                                                           Challenge
    //                                                                           =========
    /**
     * Extract St6MySql, St6PostgreSql (basic.st6.dbms)'s process to abstract class (as super class and sub-class) <br>
     * (St6MySql, St6PostgreSql (basic.st6.dbms) から抽象クラスを抽出してみましょう (スーパークラスとサブクラスの関係に))
     */
    public void test_objectOriented_writing_generalization_extractToAbstract() {
        // your confirmation code here
    }

    /**
     * Extract St6OperationSystem (basic.st6.os)'s process to concrete classes (as super class and sub-class) <br>
     * (St6OperationSystem (basic.st6.os) からコンクリートクラスを抽出してみましょう (スーパークラスとサブクラスの関係に))
     */
    public void test_objectOriented_writing_specialization_extractToConcrete() {
        // your confirmation code here
    }

    // ===================================================================================
    //                                                                           Good Luck
    //                                                                           =========
    /**
     * Extract Animal's bark() process as BarkingProcess class to also avoid large abstract class. <br>
     * (抽象クラス肥大化を抑制するためにも、Animalのbark()のプロセス(処理)をBarkingProcessクラスとして切り出しましょう)
     */
    public void test_objectOriented_writing_withDelegation() {
        // your confirmation code here
    }

    /**
     * Put barking-related classes, such as BarkingProcess and BarkedSound, into sub-package. <br>
     * (BarkingProcessやBarkedSoundなど、barking関連のクラスをサブパッケージにまとめましょう)
     * <pre>
     * e.g.
     *  objanimal
     *   |-barking
     *   |  |-BarkedSound.java
     *   |  |-BarkingProcess.java
     *   |-loud
     *   |-runner
     *   |-Animal.java
     *   |-Cat.java
     *   |-Dog.java
     *   |-...
     * </pre>
     */
    public void test_objectOriented_writing_withPackageRefactoring() {
        // your confirmation code here
    }

    /**
     * Is Zombie correct as sub-class of Animal? Analyze it in thirty seconds. (thinking only) <br>
     * (ゾンビは動物クラスのサブクラスとして適切でしょうか？30秒だけ考えてみましょう (考えるだけでOK))
     */
    public void test_objectOriented_zoo() {
        // write your memo here:
        // _/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/_/
        // is it correct?
        //
        // _/_/_/_/_/_/_/_/_/_/
    }
}

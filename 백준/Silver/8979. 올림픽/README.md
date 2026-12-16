# [Silver V] 올림픽 - 8979 

[문제 링크](https://acmicpc.net/problem/8979) 

### 성능 요약

메모리: 14260 KB, 시간: 98 ms, 언어: Kotlin (JVM), 점수: 100점

### 분류

구현, 정렬

### 제출 일자

2026년 12월 16일 19:14:51

### 문제 설명

<p>올림픽은 참가에 의의가 있기에 공식적으로는 국가간 순위를 정하지 않는다. 그러나, 많은 사람들이 자신의 국가가 얼마나 잘 하는지에 관심이 많기 때문에 비공식적으로는 국가간 순위를 정하고 있다. 두 나라가 각각 얻은 금, 은, 동메달 수가 주어지면, 보통 다음 규칙을 따라 어느 나라가 더 잘했는지 결정한다.</p>

<ol>
<li>금메달 수가 더 많은 나라 </li>
<li>금메달 수가 같으면, 은메달 수가 더 많은 나라</li>
<li>금, 은메달 수가 모두 같으면, 동메달 수가 더 많은 나라 </li>
</ol>

<p>각 국가는 1부터 N 사이의 정수로 표현된다. 한 국가의 등수는 (자신보다 더 잘한 나라 수) + 1로 정의된다. 만약 두 나라가 금, 은, 동메달 수가 모두 같다면 두 나라의 등수는 같다. 예를 들어, 1번 국가가 금메달 1개, 은메달 1개를 얻었고, 2번 국가와 3번 국가가 모두 은메달 1개를 얻었으며, 4번 국가는 메달을 얻지 못하였다면, 1번 국가가 1등, 2번 국가와 3번 국가가 공동 2등, 4번 국가가 4등이 된다. 이 경우 3등은 없다. </p>

<p>각 국가의 금, 은, 동메달 정보를 입력받아서, 어느 국가가 몇 등을 했는지 알려주는 프로그램을 작성하시오. </p>

### 입력 

 <p>입력의 첫 줄은 국가의 수 N(1 ≤ N ≤ 1,000)과 등수를 알고 싶은 국가 K(1 ≤ K ≤ N)가 빈칸을 사이에 두고 주어진다. 각 국가는 1부터 N 사이의 정수로 표현된다. 이후 N개의 각 줄에는 차례대로 각 국가를 나타내는 정수와 이 국가가 얻은 금, 은, 동메달의 수가 빈칸을 사이에 두고 주어진다. 전체 메달 수의 총합은 1,000,000 이하이다.</p>

### 출력 

 <p>출력은 단 한 줄이며, 입력받은 국가 K의 등수를 하나의 정수로 출력한다. 등수는 반드시 문제에서 정의된 방식을 따라야 한다. </p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>8</td><td class="subtask-body"><p>예제 입력, 출력</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>12</td><td class="subtask-body"><p>N = 2</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>20</td><td class="subtask-body"><p>모든 국가의 은메달 및 동메달 획득 수는 0</p>
</td></tr><tr data-subtask-id="4"><td>4</td><td>25</td><td class="subtask-body"><p>N ≤ 500</p>
</td></tr><tr data-subtask-id="5"><td>5</td><td>35</td><td class="subtask-body"><p>추가적인 제약 조건은 없다.</p>
</td></tr></tbody></table></div>


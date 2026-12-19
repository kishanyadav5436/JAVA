# JAVA
#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>

// Function prototypes
void parseExpression(const char **input);
void parseTerm(const char **input);
void parseFactor(const char **input);
void generateCode(const char *instruction);

// Global variable for temporary storage
int tempVarCount = 0;

// Generate code function
void generateCode(const char *instruction) {
    printf("%s\n", instruction);
}

// Parse expression
void parseExpression(const char **input) {
    parseTerm(input);

    while (**input == '+') {
        (*input)++;  // move pointer
        parseTerm(input);
        generateCode("ADD");  // addition
    }
}

// Parse term
void parseTerm(const char **input) {
    parseFactor(input);

    while (**input == '*') {
        (*input)++;
        parseFactor(input);
        generateCode("MUL");  // multiplication
    }
}

// Parse factor
void parseFactor(const char **input) {
    if (isdigit(**input)) {
        char num[10];
        int i = 0;

        while (isdigit(**input)) {
            num[i++] = **input;
            (*input)++;
        }
        num[i] = '\0';

        printf("PUSH %s\n", num);
    }
    else if (**input == '(') {
        (*input)++;
        parseExpression(input);

        if (**input == ')') {
            (*input)++;
        } else {
            printf("Error: Missing closing parenthesis\n");
            exit(1);
        }
    }
    else {
        printf("Error: Unexpected character %c\n", **input);
        exit(1);
    }
}

// Main function
int main() {
    char input[100];

    printf("Enter an arithmetic expression: ");
    fgets(input, sizeof(input), stdin);

    const char *inputPtr = input;

    parseExpression(&inputPtr);

    // Check extra characters
    if (*inputPtr != '\0' && *inputPtr != '\n') {
        printf("Error: Extra characters at end of input\n");
        return 1;
    }

    return 0;
}
<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0001-two-sum) |
| [0004-median-of-two-sorted-arrays](https://github.com/kishanyadav5436/JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0011-container-with-most-water](https://github.com/kishanyadav5436/JAVA/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/kishanyadav5436/JAVA/tree/master/0015-3sum) |
| [0033-search-in-rotated-sorted-array](https://github.com/kishanyadav5436/JAVA/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/kishanyadav5436/JAVA/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0042-trapping-rain-water](https://github.com/kishanyadav5436/JAVA/tree/master/0042-trapping-rain-water) |
| [0049-group-anagrams](https://github.com/kishanyadav5436/JAVA/tree/master/0049-group-anagrams) |
| [0053-maximum-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/0053-maximum-subarray) |
| [0075-sort-colors](https://github.com/kishanyadav5436/JAVA/tree/master/0075-sort-colors) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0179-largest-number](https://github.com/kishanyadav5436/JAVA/tree/master/0179-largest-number) |
| [0189-rotate-array](https://github.com/kishanyadav5436/JAVA/tree/master/0189-rotate-array) |
| [0200-number-of-islands](https://github.com/kishanyadav5436/JAVA/tree/master/0200-number-of-islands) |
| [0215-kth-largest-element-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0215-kth-largest-element-in-an-array) |
| [0217-contains-duplicate](https://github.com/kishanyadav5436/JAVA/tree/master/0217-contains-duplicate) |
| [0238-product-of-array-except-self](https://github.com/kishanyadav5436/JAVA/tree/master/0238-product-of-array-except-self) |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [0303-range-sum-query-immutable](https://github.com/kishanyadav5436/JAVA/tree/master/0303-range-sum-query-immutable) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0350-intersection-of-two-arrays-ii](https://github.com/kishanyadav5436/JAVA/tree/master/0350-intersection-of-two-arrays-ii) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/kishanyadav5436/JAVA/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/kishanyadav5436/JAVA/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0414-third-maximum-number](https://github.com/kishanyadav5436/JAVA/tree/master/0414-third-maximum-number) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0453-minimum-moves-to-equal-array-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0453-minimum-moves-to-equal-array-elements) |
| [0455-assign-cookies](https://github.com/kishanyadav5436/JAVA/tree/master/0455-assign-cookies) |
| [0502-ipo](https://github.com/kishanyadav5436/JAVA/tree/master/0502-ipo) |
| [0575-distribute-candies](https://github.com/kishanyadav5436/JAVA/tree/master/0575-distribute-candies) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0628-maximum-product-of-three-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0643-maximum-average-subarray-i](https://github.com/kishanyadav5436/JAVA/tree/master/0643-maximum-average-subarray-i) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0695-max-area-of-island](https://github.com/kishanyadav5436/JAVA/tree/master/0695-max-area-of-island) |
| [0704-binary-search](https://github.com/kishanyadav5436/JAVA/tree/master/0704-binary-search) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
| [0994-rotting-oranges](https://github.com/kishanyadav5436/JAVA/tree/master/0994-rotting-oranges) |
| [1046-last-stone-weight](https://github.com/kishanyadav5436/JAVA/tree/master/1046-last-stone-weight) |
| [1254-number-of-closed-islands](https://github.com/kishanyadav5436/JAVA/tree/master/1254-number-of-closed-islands) |
| [1352-product-of-the-last-k-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/1352-product-of-the-last-k-numbers) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/kishanyadav5436/JAVA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [1992-find-all-groups-of-farmland](https://github.com/kishanyadav5436/JAVA/tree/master/1992-find-all-groups-of-farmland) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/kishanyadav5436/JAVA/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [2089-find-target-indices-after-sorting-array](https://github.com/kishanyadav5436/JAVA/tree/master/2089-find-target-indices-after-sorting-array) |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
| [2333-minimum-sum-of-squared-difference](https://github.com/kishanyadav5436/JAVA/tree/master/2333-minimum-sum-of-squared-difference) |
| [2778-sum-of-squares-of-special-elements](https://github.com/kishanyadav5436/JAVA/tree/master/2778-sum-of-squares-of-special-elements) |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/2897-apply-operations-on-array-to-maximize-sum-of-squares) |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/kishanyadav5436/JAVA/tree/master/2916-subarrays-distinct-element-sum-of-squares-ii) |
| [3411-maximum-subarray-with-equal-products](https://github.com/kishanyadav5436/JAVA/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/kishanyadav5436/JAVA/tree/master/3551-minimum-swaps-to-sort-by-digit-sum) |
| [3619-count-islands-with-total-value-divisible-by-k](https://github.com/kishanyadav5436/JAVA/tree/master/3619-count-islands-with-total-value-divisible-by-k) |
| [3644-maximum-k-to-sort-a-permutation](https://github.com/kishanyadav5436/JAVA/tree/master/3644-maximum-k-to-sort-a-permutation) |
| [3665-twisted-mirror-path-count](https://github.com/kishanyadav5436/JAVA/tree/master/3665-twisted-mirror-path-count) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/3727-maximum-alternating-sum-of-squares) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3736-minimum-moves-to-equal-array-elements-iii](https://github.com/kishanyadav5436/JAVA/tree/master/3736-minimum-moves-to-equal-array-elements-iii) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
| [3872-longest-arithmetic-sequence-after-changing-at-most-one-element](https://github.com/kishanyadav5436/JAVA/tree/master/3872-longest-arithmetic-sequence-after-changing-at-most-one-element) |
| [3882-minimum-xor-path-in-a-grid](https://github.com/kishanyadav5436/JAVA/tree/master/3882-minimum-xor-path-in-a-grid) |
| [3886-sum-of-sortable-integers](https://github.com/kishanyadav5436/JAVA/tree/master/3886-sum-of-sortable-integers) |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
| [3942-minimum-operations-to-sort-a-permutation](https://github.com/kishanyadav5436/JAVA/tree/master/3942-minimum-operations-to-sort-a-permutation) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0001-two-sum) |
| [0049-group-anagrams](https://github.com/kishanyadav5436/JAVA/tree/master/0049-group-anagrams) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0133-clone-graph](https://github.com/kishanyadav5436/JAVA/tree/master/0133-clone-graph) |
| [0141-linked-list-cycle](https://github.com/kishanyadav5436/JAVA/tree/master/0141-linked-list-cycle) |
| [0205-isomorphic-strings](https://github.com/kishanyadav5436/JAVA/tree/master/0205-isomorphic-strings) |
| [0217-contains-duplicate](https://github.com/kishanyadav5436/JAVA/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/kishanyadav5436/JAVA/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0350-intersection-of-two-arrays-ii](https://github.com/kishanyadav5436/JAVA/tree/master/0350-intersection-of-two-arrays-ii) |
| [0383-ransom-note](https://github.com/kishanyadav5436/JAVA/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/kishanyadav5436/JAVA/tree/master/0387-first-unique-character-in-a-string) |
| [0448-find-all-numbers-disappeared-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0448-find-all-numbers-disappeared-in-an-array) |
| [0575-distribute-candies](https://github.com/kishanyadav5436/JAVA/tree/master/0575-distribute-candies) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/2897-apply-operations-on-array-to-maximize-sum-of-squares) |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/kishanyadav5436/JAVA/tree/master/2916-subarrays-distinct-element-sum-of-squares-ii) |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/kishanyadav5436/JAVA/tree/master/3551-minimum-swaps-to-sort-by-digit-sum) |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
## Linked List
|  |
| ------- |
| [0021-merge-two-sorted-lists](https://github.com/kishanyadav5436/JAVA/tree/master/0021-merge-two-sorted-lists) |
| [0083-remove-duplicates-from-sorted-list](https://github.com/kishanyadav5436/JAVA/tree/master/0083-remove-duplicates-from-sorted-list) |
| [0141-linked-list-cycle](https://github.com/kishanyadav5436/JAVA/tree/master/0141-linked-list-cycle) |
| [0206-reverse-linked-list](https://github.com/kishanyadav5436/JAVA/tree/master/0206-reverse-linked-list) |
## Recursion
|  |
| ------- |
| [0021-merge-two-sorted-lists](https://github.com/kishanyadav5436/JAVA/tree/master/0021-merge-two-sorted-lists) |
| [0206-reverse-linked-list](https://github.com/kishanyadav5436/JAVA/tree/master/0206-reverse-linked-list) |
## Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0110-balanced-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0112-path-sum) |
| [0124-binary-tree-maximum-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0124-binary-tree-maximum-path-sum) |
| [0144-binary-tree-preorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0145-binary-tree-postorder-traversal) |
| [0199-binary-tree-right-side-view](https://github.com/kishanyadav5436/JAVA/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/kishanyadav5436/JAVA/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0437-path-sum-iii](https://github.com/kishanyadav5436/JAVA/tree/master/0437-path-sum-iii) |
| [0543-diameter-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0572-subtree-of-another-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [2236-root-equals-sum-of-children](https://github.com/kishanyadav5436/JAVA/tree/master/2236-root-equals-sum-of-children) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
## Binary Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0110-balanced-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0112-path-sum) |
| [0124-binary-tree-maximum-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0124-binary-tree-maximum-path-sum) |
| [0144-binary-tree-preorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0145-binary-tree-postorder-traversal) |
| [0199-binary-tree-right-side-view](https://github.com/kishanyadav5436/JAVA/tree/master/0199-binary-tree-right-side-view) |
| [0226-invert-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/kishanyadav5436/JAVA/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0437-path-sum-iii](https://github.com/kishanyadav5436/JAVA/tree/master/0437-path-sum-iii) |
| [0543-diameter-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0572-subtree-of-another-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [2236-root-equals-sum-of-children](https://github.com/kishanyadav5436/JAVA/tree/master/2236-root-equals-sum-of-children) |
## Math
|  |
| ------- |
| [0069-sqrtx](https://github.com/kishanyadav5436/JAVA/tree/master/0069-sqrtx) |
| [0189-rotate-array](https://github.com/kishanyadav5436/JAVA/tree/master/0189-rotate-array) |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [0453-minimum-moves-to-equal-array-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0453-minimum-moves-to-equal-array-elements) |
| [0628-maximum-product-of-three-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
| [1352-product-of-the-last-k-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/1352-product-of-the-last-k-numbers) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [3360-stone-removal-game](https://github.com/kishanyadav5436/JAVA/tree/master/3360-stone-removal-game) |
| [3411-maximum-subarray-with-equal-products](https://github.com/kishanyadav5436/JAVA/tree/master/3411-maximum-subarray-with-equal-products) |
| [3723-maximize-sum-of-squares-of-digits](https://github.com/kishanyadav5436/JAVA/tree/master/3723-maximize-sum-of-squares-of-digits) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3736-minimum-moves-to-equal-array-elements-iii](https://github.com/kishanyadav5436/JAVA/tree/master/3736-minimum-moves-to-equal-array-elements-iii) |
| [3886-sum-of-sortable-integers](https://github.com/kishanyadav5436/JAVA/tree/master/3886-sum-of-sortable-integers) |
## Binary Search
|  |
| ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/kishanyadav5436/JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0033-search-in-rotated-sorted-array](https://github.com/kishanyadav5436/JAVA/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/kishanyadav5436/JAVA/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0069-sqrtx](https://github.com/kishanyadav5436/JAVA/tree/master/0069-sqrtx) |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [0350-intersection-of-two-arrays-ii](https://github.com/kishanyadav5436/JAVA/tree/master/0350-intersection-of-two-arrays-ii) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/kishanyadav5436/JAVA/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0704-binary-search](https://github.com/kishanyadav5436/JAVA/tree/master/0704-binary-search) |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
| [2089-find-target-indices-after-sorting-array](https://github.com/kishanyadav5436/JAVA/tree/master/2089-find-target-indices-after-sorting-array) |
| [2333-minimum-sum-of-squared-difference](https://github.com/kishanyadav5436/JAVA/tree/master/2333-minimum-sum-of-squared-difference) |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
## Newton's Method
|  |
| ------- |
| [0069-sqrtx](https://github.com/kishanyadav5436/JAVA/tree/master/0069-sqrtx) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0020-valid-parentheses) |
| [0042-trapping-rain-water](https://github.com/kishanyadav5436/JAVA/tree/master/0042-trapping-rain-water) |
| [0094-binary-tree-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0094-binary-tree-inorder-traversal) |
| [0144-binary-tree-preorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0145-binary-tree-postorder-traversal) |
| [0921-minimum-add-to-make-parentheses-valid](https://github.com/kishanyadav5436/JAVA/tree/master/0921-minimum-add-to-make-parentheses-valid) |
| [1021-remove-outermost-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/1021-remove-outermost-parentheses) |
| [1541-minimum-insertions-to-balance-a-parentheses-string](https://github.com/kishanyadav5436/JAVA/tree/master/1541-minimum-insertions-to-balance-a-parentheses-string) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/kishanyadav5436/JAVA/tree/master/3561-resulting-string-after-adjacent-removals) |
## Depth-First Search
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0098-validate-binary-search-tree) |
| [0100-same-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0110-balanced-binary-tree) |
| [0112-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0112-path-sum) |
| [0124-binary-tree-maximum-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0124-binary-tree-maximum-path-sum) |
| [0133-clone-graph](https://github.com/kishanyadav5436/JAVA/tree/master/0133-clone-graph) |
| [0144-binary-tree-preorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0145-binary-tree-postorder-traversal) |
| [0199-binary-tree-right-side-view](https://github.com/kishanyadav5436/JAVA/tree/master/0199-binary-tree-right-side-view) |
| [0200-number-of-islands](https://github.com/kishanyadav5436/JAVA/tree/master/0200-number-of-islands) |
| [0226-invert-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/kishanyadav5436/JAVA/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0437-path-sum-iii](https://github.com/kishanyadav5436/JAVA/tree/master/0437-path-sum-iii) |
| [0543-diameter-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0543-diameter-of-binary-tree) |
| [0572-subtree-of-another-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0572-subtree-of-another-tree) |
| [0695-max-area-of-island](https://github.com/kishanyadav5436/JAVA/tree/master/0695-max-area-of-island) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/kishanyadav5436/JAVA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1254-number-of-closed-islands](https://github.com/kishanyadav5436/JAVA/tree/master/1254-number-of-closed-islands) |
| [1992-find-all-groups-of-farmland](https://github.com/kishanyadav5436/JAVA/tree/master/1992-find-all-groups-of-farmland) |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
| [3619-count-islands-with-total-value-divisible-by-k](https://github.com/kishanyadav5436/JAVA/tree/master/3619-count-islands-with-total-value-divisible-by-k) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
## Design
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0295-find-median-from-data-stream) |
| [0303-range-sum-query-immutable](https://github.com/kishanyadav5436/JAVA/tree/master/0303-range-sum-query-immutable) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [0933-number-of-recent-calls](https://github.com/kishanyadav5436/JAVA/tree/master/0933-number-of-recent-calls) |
| [1352-product-of-the-last-k-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/1352-product-of-the-last-k-numbers) |
## Prefix Sum
|  |
| ------- |
| [0238-product-of-array-except-self](https://github.com/kishanyadav5436/JAVA/tree/master/0238-product-of-array-except-self) |
| [0303-range-sum-query-immutable](https://github.com/kishanyadav5436/JAVA/tree/master/0303-range-sum-query-immutable) |
| [1352-product-of-the-last-k-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/1352-product-of-the-last-k-numbers) |
## Bit Manipulation
|  |
| ------- |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/2897-apply-operations-on-array-to-maximize-sum-of-squares) |
| [3644-maximum-k-to-sort-a-permutation](https://github.com/kishanyadav5436/JAVA/tree/master/3644-maximum-k-to-sort-a-permutation) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
| [3882-minimum-xor-path-in-a-grid](https://github.com/kishanyadav5436/JAVA/tree/master/3882-minimum-xor-path-in-a-grid) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/kishanyadav5436/JAVA/tree/master/0015-3sum) |
| [0049-group-anagrams](https://github.com/kishanyadav5436/JAVA/tree/master/0049-group-anagrams) |
| [0075-sort-colors](https://github.com/kishanyadav5436/JAVA/tree/master/0075-sort-colors) |
| [0179-largest-number](https://github.com/kishanyadav5436/JAVA/tree/master/0179-largest-number) |
| [0215-kth-largest-element-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0215-kth-largest-element-in-an-array) |
| [0217-contains-duplicate](https://github.com/kishanyadav5436/JAVA/tree/master/0217-contains-duplicate) |
| [0242-valid-anagram](https://github.com/kishanyadav5436/JAVA/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/kishanyadav5436/JAVA/tree/master/0268-missing-number) |
| [0295-find-median-from-data-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0295-find-median-from-data-stream) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0350-intersection-of-two-arrays-ii](https://github.com/kishanyadav5436/JAVA/tree/master/0350-intersection-of-two-arrays-ii) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/kishanyadav5436/JAVA/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0414-third-maximum-number](https://github.com/kishanyadav5436/JAVA/tree/master/0414-third-maximum-number) |
| [0455-assign-cookies](https://github.com/kishanyadav5436/JAVA/tree/master/0455-assign-cookies) |
| [0502-ipo](https://github.com/kishanyadav5436/JAVA/tree/master/0502-ipo) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0628-maximum-product-of-three-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/0628-maximum-product-of-three-numbers) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
| [2089-find-target-indices-after-sorting-array](https://github.com/kishanyadav5436/JAVA/tree/master/2089-find-target-indices-after-sorting-array) |
| [2333-minimum-sum-of-squared-difference](https://github.com/kishanyadav5436/JAVA/tree/master/2333-minimum-sum-of-squared-difference) |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/kishanyadav5436/JAVA/tree/master/3551-minimum-swaps-to-sort-by-digit-sum) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/3727-maximum-alternating-sum-of-squares) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3886-sum-of-sortable-integers](https://github.com/kishanyadav5436/JAVA/tree/master/3886-sum-of-sortable-integers) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/kishanyadav5436/JAVA/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/kishanyadav5436/JAVA/tree/master/0015-3sum) |
| [0042-trapping-rain-water](https://github.com/kishanyadav5436/JAVA/tree/master/0042-trapping-rain-water) |
| [0075-sort-colors](https://github.com/kishanyadav5436/JAVA/tree/master/0075-sort-colors) |
| [0125-valid-palindrome](https://github.com/kishanyadav5436/JAVA/tree/master/0125-valid-palindrome) |
| [0141-linked-list-cycle](https://github.com/kishanyadav5436/JAVA/tree/master/0141-linked-list-cycle) |
| [0189-rotate-array](https://github.com/kishanyadav5436/JAVA/tree/master/0189-rotate-array) |
| [0295-find-median-from-data-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0295-find-median-from-data-stream) |
| [0344-reverse-string](https://github.com/kishanyadav5436/JAVA/tree/master/0344-reverse-string) |
| [0350-intersection-of-two-arrays-ii](https://github.com/kishanyadav5436/JAVA/tree/master/0350-intersection-of-two-arrays-ii) |
| [0455-assign-cookies](https://github.com/kishanyadav5436/JAVA/tree/master/0455-assign-cookies) |
| [0557-reverse-words-in-a-string-iii](https://github.com/kishanyadav5436/JAVA/tree/master/0557-reverse-words-in-a-string-iii) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/kishanyadav5436/JAVA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [3884-first-matching-character-from-both-ends](https://github.com/kishanyadav5436/JAVA/tree/master/3884-first-matching-character-from-both-ends) |
| [3983-subsequence-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3983-subsequence-after-one-replacement) |
## String
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0020-valid-parentheses) |
| [0049-group-anagrams](https://github.com/kishanyadav5436/JAVA/tree/master/0049-group-anagrams) |
| [0125-valid-palindrome](https://github.com/kishanyadav5436/JAVA/tree/master/0125-valid-palindrome) |
| [0179-largest-number](https://github.com/kishanyadav5436/JAVA/tree/master/0179-largest-number) |
| [0205-isomorphic-strings](https://github.com/kishanyadav5436/JAVA/tree/master/0205-isomorphic-strings) |
| [0242-valid-anagram](https://github.com/kishanyadav5436/JAVA/tree/master/0242-valid-anagram) |
| [0301-remove-invalid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0301-remove-invalid-parentheses) |
| [0344-reverse-string](https://github.com/kishanyadav5436/JAVA/tree/master/0344-reverse-string) |
| [0383-ransom-note](https://github.com/kishanyadav5436/JAVA/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/kishanyadav5436/JAVA/tree/master/0387-first-unique-character-in-a-string) |
| [0557-reverse-words-in-a-string-iii](https://github.com/kishanyadav5436/JAVA/tree/master/0557-reverse-words-in-a-string-iii) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0921-minimum-add-to-make-parentheses-valid](https://github.com/kishanyadav5436/JAVA/tree/master/0921-minimum-add-to-make-parentheses-valid) |
| [1021-remove-outermost-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/1021-remove-outermost-parentheses) |
| [1541-minimum-insertions-to-balance-a-parentheses-string](https://github.com/kishanyadav5436/JAVA/tree/master/1541-minimum-insertions-to-balance-a-parentheses-string) |
| [1844-replace-all-digits-with-characters](https://github.com/kishanyadav5436/JAVA/tree/master/1844-replace-all-digits-with-characters) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/kishanyadav5436/JAVA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/kishanyadav5436/JAVA/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/kishanyadav5436/JAVA/tree/master/3561-resulting-string-after-adjacent-removals) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
| [3884-first-matching-character-from-both-ends](https://github.com/kishanyadav5436/JAVA/tree/master/3884-first-matching-character-from-both-ends) |
| [3970-shortest-path-with-at-most-k-consecutive-identical-characters](https://github.com/kishanyadav5436/JAVA/tree/master/3970-shortest-path-with-at-most-k-consecutive-identical-characters) |
| [3983-subsequence-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3983-subsequence-after-one-replacement) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/kishanyadav5436/JAVA/tree/master/0011-container-with-most-water) |
| [0179-largest-number](https://github.com/kishanyadav5436/JAVA/tree/master/0179-largest-number) |
| [0455-assign-cookies](https://github.com/kishanyadav5436/JAVA/tree/master/0455-assign-cookies) |
| [0502-ipo](https://github.com/kishanyadav5436/JAVA/tree/master/0502-ipo) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0921-minimum-add-to-make-parentheses-valid](https://github.com/kishanyadav5436/JAVA/tree/master/0921-minimum-add-to-make-parentheses-valid) |
| [1541-minimum-insertions-to-balance-a-parentheses-string](https://github.com/kishanyadav5436/JAVA/tree/master/1541-minimum-insertions-to-balance-a-parentheses-string) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/kishanyadav5436/JAVA/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2333-minimum-sum-of-squared-difference](https://github.com/kishanyadav5436/JAVA/tree/master/2333-minimum-sum-of-squared-difference) |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/2897-apply-operations-on-array-to-maximize-sum-of-squares) |
| [3723-maximize-sum-of-squares-of-digits](https://github.com/kishanyadav5436/JAVA/tree/master/3723-maximize-sum-of-squares-of-digits) |
| [3727-maximum-alternating-sum-of-squares](https://github.com/kishanyadav5436/JAVA/tree/master/3727-maximum-alternating-sum-of-squares) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/kishanyadav5436/JAVA/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
## Quicksort
|  |
| ------- |
| [0075-sort-colors](https://github.com/kishanyadav5436/JAVA/tree/master/0075-sort-colors) |
| [0455-assign-cookies](https://github.com/kishanyadav5436/JAVA/tree/master/0455-assign-cookies) |
## Divide and Conquer
|  |
| ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/kishanyadav5436/JAVA/tree/master/0004-median-of-two-sorted-arrays) |
| [0053-maximum-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/0053-maximum-subarray) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0215-kth-largest-element-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0215-kth-largest-element-in-an-array) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
## Dynamic Programming
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/kishanyadav5436/JAVA/tree/master/0042-trapping-rain-water) |
| [0053-maximum-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/0053-maximum-subarray) |
| [0124-binary-tree-maximum-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0124-binary-tree-maximum-path-sum) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/kishanyadav5436/JAVA/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/kishanyadav5436/JAVA/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [3665-twisted-mirror-path-count](https://github.com/kishanyadav5436/JAVA/tree/master/3665-twisted-mirror-path-count) |
| [3882-minimum-xor-path-in-a-grid](https://github.com/kishanyadav5436/JAVA/tree/master/3882-minimum-xor-path-in-a-grid) |
## Monotonic Stack
|  |
| ------- |
| [0042-trapping-rain-water](https://github.com/kishanyadav5436/JAVA/tree/master/0042-trapping-rain-water) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Heap (Priority Queue)
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0215-kth-largest-element-in-an-array) |
| [0295-find-median-from-data-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0295-find-median-from-data-stream) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0373-find-k-pairs-with-smallest-sums](https://github.com/kishanyadav5436/JAVA/tree/master/0373-find-k-pairs-with-smallest-sums) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/kishanyadav5436/JAVA/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0502-ipo](https://github.com/kishanyadav5436/JAVA/tree/master/0502-ipo) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
| [1046-last-stone-weight](https://github.com/kishanyadav5436/JAVA/tree/master/1046-last-stone-weight) |
| [2333-minimum-sum-of-squared-difference](https://github.com/kishanyadav5436/JAVA/tree/master/2333-minimum-sum-of-squared-difference) |
| [3970-shortest-path-with-at-most-k-consecutive-identical-characters](https://github.com/kishanyadav5436/JAVA/tree/master/3970-shortest-path-with-at-most-k-consecutive-identical-characters) |
## Merge Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
## Bucket Sort
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
## Radix Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
## Counting Sort
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0383-ransom-note](https://github.com/kishanyadav5436/JAVA/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/kishanyadav5436/JAVA/tree/master/0387-first-unique-character-in-a-string) |
| [0621-task-scheduler](https://github.com/kishanyadav5436/JAVA/tree/master/0621-task-scheduler) |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
| [0912-sort-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0912-sort-an-array) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/kishanyadav5436/JAVA/tree/master/0075-sort-colors) |
## Queue
|  |
| ------- |
| [0387-first-unique-character-in-a-string](https://github.com/kishanyadav5436/JAVA/tree/master/0387-first-unique-character-in-a-string) |
| [0933-number-of-recent-calls](https://github.com/kishanyadav5436/JAVA/tree/master/0933-number-of-recent-calls) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Quickselect
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/kishanyadav5436/JAVA/tree/master/0215-kth-largest-element-in-an-array) |
| [0347-top-k-frequent-elements](https://github.com/kishanyadav5436/JAVA/tree/master/0347-top-k-frequent-elements) |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
## Sliding Window
|  |
| ------- |
| [0643-maximum-average-subarray-i](https://github.com/kishanyadav5436/JAVA/tree/master/0643-maximum-average-subarray-i) |
| [3411-maximum-subarray-with-equal-products](https://github.com/kishanyadav5436/JAVA/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Bracket Sequences
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0020-valid-parentheses) |
| [0921-minimum-add-to-make-parentheses-valid](https://github.com/kishanyadav5436/JAVA/tree/master/0921-minimum-add-to-make-parentheses-valid) |
| [1021-remove-outermost-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/1021-remove-outermost-parentheses) |
| [1541-minimum-insertions-to-balance-a-parentheses-string](https://github.com/kishanyadav5436/JAVA/tree/master/1541-minimum-insertions-to-balance-a-parentheses-string) |
## Data Stream
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0295-find-median-from-data-stream) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [0933-number-of-recent-calls](https://github.com/kishanyadav5436/JAVA/tree/master/0933-number-of-recent-calls) |
| [1352-product-of-the-last-k-numbers](https://github.com/kishanyadav5436/JAVA/tree/master/1352-product-of-the-last-k-numbers) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/kishanyadav5436/JAVA/tree/master/0141-linked-list-cycle) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/kishanyadav5436/JAVA/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0104-maximum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0112-path-sum) |
| [0133-clone-graph](https://github.com/kishanyadav5436/JAVA/tree/master/0133-clone-graph) |
| [0199-binary-tree-right-side-view](https://github.com/kishanyadav5436/JAVA/tree/master/0199-binary-tree-right-side-view) |
| [0200-number-of-islands](https://github.com/kishanyadav5436/JAVA/tree/master/0200-number-of-islands) |
| [0226-invert-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0226-invert-binary-tree) |
| [0301-remove-invalid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0301-remove-invalid-parentheses) |
| [0695-max-area-of-island](https://github.com/kishanyadav5436/JAVA/tree/master/0695-max-area-of-island) |
| [0994-rotting-oranges](https://github.com/kishanyadav5436/JAVA/tree/master/0994-rotting-oranges) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/kishanyadav5436/JAVA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1254-number-of-closed-islands](https://github.com/kishanyadav5436/JAVA/tree/master/1254-number-of-closed-islands) |
| [1992-find-all-groups-of-farmland](https://github.com/kishanyadav5436/JAVA/tree/master/1992-find-all-groups-of-farmland) |
| [3619-count-islands-with-total-value-divisible-by-k](https://github.com/kishanyadav5436/JAVA/tree/master/3619-count-islands-with-total-value-divisible-by-k) |
## Binary Search Tree
|  |
| ------- |
| [0098-validate-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0098-validate-binary-search-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/kishanyadav5436/JAVA/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/kishanyadav5436/JAVA/tree/master/0703-kth-largest-element-in-a-stream) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
## Binary Lifting
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
## Lowest Common Ancestor
|  |
| ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
## String Matching
|  |
| ------- |
| [0572-subtree-of-another-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0572-subtree-of-another-tree) |
## Hash Function
|  |
| ------- |
| [0572-subtree-of-another-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0572-subtree-of-another-tree) |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
## DP on Trees
|  |
| ------- |
| [0124-binary-tree-maximum-path-sum](https://github.com/kishanyadav5436/JAVA/tree/master/0124-binary-tree-maximum-path-sum) |
| [0543-diameter-of-binary-tree](https://github.com/kishanyadav5436/JAVA/tree/master/0543-diameter-of-binary-tree) |
## Geometry
|  |
| ------- |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
## K-D Tree
|  |
| ------- |
| [0973-k-closest-points-to-origin](https://github.com/kishanyadav5436/JAVA/tree/master/0973-k-closest-points-to-origin) |
## Trie
|  |
| ------- |
| [0692-top-k-frequent-words](https://github.com/kishanyadav5436/JAVA/tree/master/0692-top-k-frequent-words) |
## Matrix
|  |
| ------- |
| [0200-number-of-islands](https://github.com/kishanyadav5436/JAVA/tree/master/0200-number-of-islands) |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/kishanyadav5436/JAVA/tree/master/0378-kth-smallest-element-in-a-sorted-matrix) |
| [0695-max-area-of-island](https://github.com/kishanyadav5436/JAVA/tree/master/0695-max-area-of-island) |
| [0994-rotting-oranges](https://github.com/kishanyadav5436/JAVA/tree/master/0994-rotting-oranges) |
| [1254-number-of-closed-islands](https://github.com/kishanyadav5436/JAVA/tree/master/1254-number-of-closed-islands) |
| [1992-find-all-groups-of-farmland](https://github.com/kishanyadav5436/JAVA/tree/master/1992-find-all-groups-of-farmland) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/kishanyadav5436/JAVA/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [3619-count-islands-with-total-value-divisible-by-k](https://github.com/kishanyadav5436/JAVA/tree/master/3619-count-islands-with-total-value-divisible-by-k) |
| [3665-twisted-mirror-path-count](https://github.com/kishanyadav5436/JAVA/tree/master/3665-twisted-mirror-path-count) |
| [3882-minimum-xor-path-in-a-grid](https://github.com/kishanyadav5436/JAVA/tree/master/3882-minimum-xor-path-in-a-grid) |
## Union-Find
|  |
| ------- |
| [0200-number-of-islands](https://github.com/kishanyadav5436/JAVA/tree/master/0200-number-of-islands) |
| [0695-max-area-of-island](https://github.com/kishanyadav5436/JAVA/tree/master/0695-max-area-of-island) |
| [1254-number-of-closed-islands](https://github.com/kishanyadav5436/JAVA/tree/master/1254-number-of-closed-islands) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
| [3619-count-islands-with-total-value-divisible-by-k](https://github.com/kishanyadav5436/JAVA/tree/master/3619-count-islands-with-total-value-divisible-by-k) |
## Graph Theory
|  |
| ------- |
| [0133-clone-graph](https://github.com/kishanyadav5436/JAVA/tree/master/0133-clone-graph) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/kishanyadav5436/JAVA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
| [3970-shortest-path-with-at-most-k-consecutive-identical-characters](https://github.com/kishanyadav5436/JAVA/tree/master/3970-shortest-path-with-at-most-k-consecutive-identical-characters) |
## Backtracking
|  |
| ------- |
| [0301-remove-invalid-parentheses](https://github.com/kishanyadav5436/JAVA/tree/master/0301-remove-invalid-parentheses) |
## Enumeration
|  |
| ------- |
| [2778-sum-of-squares-of-special-elements](https://github.com/kishanyadav5436/JAVA/tree/master/2778-sum-of-squares-of-special-elements) |
| [3411-maximum-subarray-with-equal-products](https://github.com/kishanyadav5436/JAVA/tree/master/3411-maximum-subarray-with-equal-products) |
| [3872-longest-arithmetic-sequence-after-changing-at-most-one-element](https://github.com/kishanyadav5436/JAVA/tree/master/3872-longest-arithmetic-sequence-after-changing-at-most-one-element) |
| [3886-sum-of-sortable-integers](https://github.com/kishanyadav5436/JAVA/tree/master/3886-sum-of-sortable-integers) |
## Binary Indexed Tree
|  |
| ------- |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/kishanyadav5436/JAVA/tree/master/2916-subarrays-distinct-element-sum-of-squares-ii) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
## Segment Tree
|  |
| ------- |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/kishanyadav5436/JAVA/tree/master/2916-subarrays-distinct-element-sum-of-squares-ii) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3841-palindromic-path-queries-in-a-tree](https://github.com/kishanyadav5436/JAVA/tree/master/3841-palindromic-path-queries-in-a-tree) |
## Memoization
|  |
| ------- |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
## Combinatorics
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
## Fermat's Little Theorem
|  |
| ------- |
| [1569-number-of-ways-to-reorder-array-to-get-same-bst](https://github.com/kishanyadav5436/JAVA/tree/master/1569-number-of-ways-to-reorder-array-to-get-same-bst) |
## Shortest Path
|  |
| ------- |
| [3970-shortest-path-with-at-most-k-consecutive-identical-characters](https://github.com/kishanyadav5436/JAVA/tree/master/3970-shortest-path-with-at-most-k-consecutive-identical-characters) |
## Monotonic Queue
|  |
| ------- |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/kishanyadav5436/JAVA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Number Theory
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
| [3411-maximum-subarray-with-equal-products](https://github.com/kishanyadav5436/JAVA/tree/master/3411-maximum-subarray-with-equal-products) |
## Rolling Hash
|  |
| ------- |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
## Suffix Array
|  |
| ------- |
| [3934-smallest-unique-subarray](https://github.com/kishanyadav5436/JAVA/tree/master/3934-smallest-unique-subarray) |
## Simulation
|  |
| ------- |
| [3360-stone-removal-game](https://github.com/kishanyadav5436/JAVA/tree/master/3360-stone-removal-game) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/kishanyadav5436/JAVA/tree/master/3561-resulting-string-after-adjacent-removals) |
## Least Common Multiple
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
## Euclidean Algorithm
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
## Greatest Common Divisor
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
## Inclusion-Exclusion Principle
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/kishanyadav5436/JAVA/tree/master/1201-ugly-number-iii) |
## Topological Sort
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/kishanyadav5436/JAVA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Directed Acyclic Graph
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/kishanyadav5436/JAVA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Eulerian Circuit
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
## Eulerian Path
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
## Semi-Eulerian Graph
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/kishanyadav5436/JAVA/tree/master/2097-valid-arrangement-of-pairs) |
<!---LeetCode Topics End-->
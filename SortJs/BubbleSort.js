function BubbleSort(array) {
    const len = array.length; // Length of the array
    // Renz Jerik C. Viloria COM 241
    for (let i = 0; i < len - 1; i++) {
        for (let j = 0; j < len  - i - 1; j++) {
            if (array[j] > array[j + 1]) {
                let temp = array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
            }
        }
    }
    return array;
}

const array = [7, 12, 9, 11, 3];
const sorted = BubbleSort(array);1
console.log(sorted.join(", "));
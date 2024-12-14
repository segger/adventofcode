package main

import (
	"bufio"
	"fmt"
	"os"
	"slices"
	"strconv"
	"strings"
)

func main() {
	fmt.Println("main")
	file, _ := os.Open("day1.txt")
	defer file.Close()

	// star1(file)
	star2(file)
}

func star1(file *os.File) {
	left := []int{}
	right := []int{}

	scanner := bufio.NewScanner(file)
	for scanner.Scan() {
		nbrs := strings.Fields(scanner.Text())
		nbr0, _ := strconv.Atoi(nbrs[0])
		nbr1, _ := strconv.Atoi(nbrs[1])
		left = append(left, nbr0)
		right = append(right, nbr1)
	}

	slices.Sort(left)
	slices.Sort(right)

	sum := 0
	for i := 0; i < len(left); i++ {
		value := left[i] - right[i]
		tmp := value >> 31
		value ^= tmp
		value += tmp & 1
		sum += value
	}

	fmt.Println(sum)
}

func star2(file *os.File) {
	left := []int{}
	right := []int{}

	scanner := bufio.NewScanner(file)
	for scanner.Scan() {
		nbrs := strings.Fields(scanner.Text())
		nbr0, _ := strconv.Atoi(nbrs[0])
		nbr1, _ := strconv.Atoi(nbrs[1])
		left = append(left, nbr0)
		right = append(right, nbr1)
	}

	sum := 0
	for i := 0; i < len(left); i++ {
		count := 0
		for j := 0; j < len(right); j++ {
			if left[i] == right[j] {
				count++
			}
		}
		sum += left[i] * count
	}

	fmt.Println(sum)
}

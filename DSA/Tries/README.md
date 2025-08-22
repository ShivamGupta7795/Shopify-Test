# Tries (Prefix Trees)

## Overview

Trie is a tree-like data structure used to store and search strings efficiently. Also known as prefix tree, it's particularly useful for problems involving string prefixes and word searches.

## Structure

- **Root**: Empty node at the top
- **Nodes**: Each node represents a character
- **Edges**: Path from root to node represents a string prefix
- **End Marker**: Flag to indicate end of a complete word

## Time Complexity

- **Insert**: O(m) where m is length of string
- **Search**: O(m) where m is length of string
- **Delete**: O(m) where m is length of string
- **Space**: O(ALPHABET_SIZE × N × M) worst case

## Core Operations

1. **Insert**: Add a string to the trie
2. **Search**: Check if string exists in trie
3. **StartsWith**: Check if any string starts with given prefix
4. **Delete**: Remove string from trie

## Common Use Cases

1. **Autocomplete**: Suggest words based on prefix
2. **Spell Checker**: Check if word exists in dictionary
3. **IP Routing**: Longest prefix matching
4. **Word Games**: Boggle, word search puzzles
5. **String Matching**: Pattern matching algorithms

## Advanced Variations

- **Compressed Trie**: Reduce space by compressing single-child paths
- **Suffix Trie**: Store all suffixes of strings
- **Ternary Search Trie**: Space-efficient alternative

## Implementation Tips

- Use HashMap for variable alphabet size
- Use array for fixed alphabet (e.g., lowercase letters)
- Add word count for duplicate handling
- Implement lazy deletion for efficiency

## Key Problems to Practice

- Implement Trie (Prefix Tree)
- Word Search II
- Add and Search Word
- Replace Words
- Maximum XOR of Two Numbers
- Word Break II
- Design Search Autocomplete System
